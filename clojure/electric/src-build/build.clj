(ns build
  (:require
   [clojure.tools.build.api :as b]
   [clojure.tools.logging :as log]
   [shadow.cljs.devtools.api :as shadow-api]
   [shadow.cljs.devtools.server :as shadow-server]))

(def electric-user-version
  (try
    (b/git-process {:git-args "describe --tags --long --always --dirty"})
    (catch Exception _ "v0.1.0-snapshot")))

(defn build-client
  "Build Electric app client, invoked via `clj -X:build:prod build-client`"
  [argmap]
  (let [{:keys [optimize debug verbose]
         :or {optimize true, debug false, verbose false}
         :as config}
        (assoc argmap :hyperfiddle.electric/user-version electric-user-version)]
    (b/delete {:path "resources/public/electric_pulse/js"})
    (b/delete {:path "resources/electric-manifest.edn"})

    ;; Bake user-version into manifest artifact
    (b/write-file {:path "resources/electric-manifest.edn" :content config})

    (shadow-server/start!)
    (as->
        (shadow-api/release :prod
          {:debug debug
           :verbose verbose
           :config-merge
           [{:compiler-options {:optimizations (if optimize :advanced :simple)}
             :closure-defines {'hyperfiddle.electric-client/ELECTRIC_USER_VERSION electric-user-version}}]})
        shadow-status
      (assert (= shadow-status :done) "shadow-api/release error"))
    (shadow-server/stop!)
    (log/info "⚡ Client build successful. Version:" electric-user-version)))

(def class-dir "target/classes")

(defn uberjar
  [{:keys [optimize debug verbose ::jar-name ::skip-client]
    :or {optimize true, debug false, verbose false, skip-client false}
    :as args}]
  (log/info `uberjar (pr-str args))
  (b/delete {:path "target"})

  (when-not skip-client
    (build-client {:optimize optimize, :debug debug, :verbose verbose}))

  (b/copy-dir {:target-dir class-dir :src-dirs ["src" "src-prod" "resources"]})
  (let [jar-name (or (some-> jar-name str)
                     (format "target/electric-pulse-%s.jar" electric-user-version))
        aliases [:prod]]
    (log/info `uberjar "included aliases:" aliases)
    (b/uber {:class-dir class-dir
             :uber-file jar-name
             :basis (b/create-basis {:project "deps.edn" :aliases aliases})})
    (log/info "⚡ Uberjar generated:" jar-name)))
