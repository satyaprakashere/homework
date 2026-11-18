(ns prod
  (:require
   #?(:clj [clojure.edn :as edn])
   #?(:clj [clojure.java.io :as io])
   #?(:clj [clojure.tools.logging :as log])
   [contrib.assert :refer [check]]
   electric-pulse.main
   #?(:clj [electric-pulse.server-jetty :as jetty])
   [hyperfiddle.electric :as e])
  #?(:cljs (:require-macros [prod :refer [compile-time-resource]])))

(defmacro compile-time-resource [filename]
  (some-> filename io/resource slurp edn/read-string))

(def config
  (merge
    (compile-time-resource "electric-manifest.edn")
    {:host "0.0.0.0"
     :port 8080
     :resources-path "public/electric_pulse"
     :manifest-path "public/electric_pulse/js/manifest.edn"}))

#?(:clj
   (defn -main [& {:strs [] :as args}]
     (log/info "⚡ Starting Electric Pulse production server..." (pr-str config))
     (check string? (::e/user-version config))
     (jetty/start-server!
       (fn [ring-req] (e/boot-server {} electric-pulse.main/Main ring-req))
       config)))

#?(:cljs
   (do
     (def electric-entrypoint (e/boot-client {} electric-pulse.main/Main nil))
     (defn ^:export start! []
       (electric-entrypoint
         #(js/console.log "⚡ Electric reactor started:" %)
         #(js/console.error "❌ Electric reactor error:" %)))))
