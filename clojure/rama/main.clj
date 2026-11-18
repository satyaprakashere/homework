(ns main
  (:use [com.rpl.rama]
        [com.rpl.rama.path])
  (:require [com.rpl.rama.test :as rtest]
            [com.rpl.rama.ops :as ops]
            [com.rpl.rama.aggs :as aggs]
            [clojure.string :as str])
  (:gen-class))

;; 1. Define the Rama Module
(defmodule WordCountModule [setup topologies]
  ;; Declare an input depot partitioned by the first word (or randomly)
  (declare-depot setup *sentences-depot :random)

  ;; Create a stream topology for processing incoming data
  (let [s (stream-topology topologies "word-count")]
    ;; Declare a partitioned PState (durable index) mapping word -> count
    (declare-pstate s $$word-counts {String Long})

    ;; Define the ETL dataflow
    (<<sources s
      (source> *sentences-depot :> *sentence)
      (str/split (str/lower-case *sentence) #"\s+" :> *words)
      ;; Explode the sequence of words and hash-partition by word
      (ops/explode *words :> *word)
      (|hash *word)
      ;; Increment the count in the PState
      (+compound $$word-counts {*word (aggs/+count)}))))

;; 2. Main entry point using an In-Process Cluster (IPC)
(defn -main [& args]
  ;; Start an in-memory Rama cluster for local development/testing
  (with-open [ipc (rtest/create-ipc)]
    ;; Launch the module with 2 tasks and 1 worker
    (rtest/launch-module! ipc WordCountModule {:tasks 2 :threads 1})

    (let [module-name (get-module-name WordCountModule)
          ;; Obtain client handles to the depot and PState
          depot       (foreign-depot ipc module-name "*sentences-depot")
          word-counts (foreign-pstate ipc module-name "$$word-counts")]

      ;; Append data to the depot
      (foreign-append! depot "Hello Rama world")
      (foreign-append! depot "Hello Clojure world")

      ;; Query the PState (foreign-select returns a vector of matching results)
      (println "Count for 'hello':" (foreign-select-one (keypath "hello") word-counts))
      (println "Count for 'rama':"  (foreign-select-one (keypath "rama") word-counts))
      (println "Count for 'world':" (foreign-select-one (keypath "world") word-counts))))
  (shutdown-agents)
  (System/exit 0))

(apply -main *command-line-args*)
