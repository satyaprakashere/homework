(ns dev
  (:require
   electric-pulse.main
   [hyperfiddle.electric :as e]
   #?(:clj [electric-pulse.server-jetty :as jetty])
   #?(:clj [shadow.cljs.devtools.api :as shadow])
   #?(:clj [shadow.cljs.devtools.server :as shadow-server])
   #?(:clj [clojure.tools.logging :as log])))

(comment (-main))

#?(:clj
   (do
     (def config
       {:host "0.0.0.0"
        :port 8080
        :resources-path "public/electric_pulse"
        :manifest-path "public/electric_pulse/js/manifest.edn"})

     (defn -main [& args]
       (log/info "⚡ Starting Electric Pulse compiler and server...")
       (shadow-server/start!)
       (shadow/watch :dev)

       (def server (jetty/start-server!
                     (fn [ring-request]
                       (e/boot-server {} electric-pulse.main/Main ring-request))
                     config))
       (log/info "⚡ Electric Pulse is live at http://localhost:8080"))))

#?(:cljs
   (do
     (def electric-entrypoint (e/boot-client {} electric-pulse.main/Main nil))

     (defonce reactor nil)

     (defn ^:dev/after-load ^:export start! []
       (set! reactor (electric-entrypoint
                       #(js/console.log "⚡ Electric reactor started successfully" %)
                       #(js/console.error "❌ Electric reactor error:" %))))

     (defn ^:dev/before-load stop! []
       (when reactor (reactor))
       (set! reactor nil))))
