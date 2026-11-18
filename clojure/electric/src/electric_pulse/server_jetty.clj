(ns electric-pulse.server-jetty
  "Electric integrated into Ring + Jetty."
  (:require
   [clojure.edn :as edn]
   [clojure.java.io :as io]
   [clojure.string :as str]
   [clojure.tools.logging :as log]
   [contrib.assert :refer [check]]
   [hyperfiddle.electric-ring-adapter :as electric-ring]
   [ring.adapter.jetty :as ring]
   [ring.middleware.content-type :refer [wrap-content-type]]
   [ring.middleware.cookies :as cookies]
   [ring.middleware.params :refer [wrap-params]]
   [ring.middleware.resource :refer [wrap-resource]]
   [ring.util.response :as res])
  (:import
   (org.eclipse.jetty.server.handler.gzip GzipHandler)
   (org.eclipse.jetty.websocket.server.config JettyWebSocketServletContainerInitializer JettyWebSocketServletContainerInitializer$Configurator)))

(defn electric-websocket-middleware
  "Open a websocket and boot an Electric server program defined by `entrypoint`."
  [next-handler config entrypoint]
  (-> (electric-ring/wrap-electric-websocket next-handler entrypoint)
      (cookies/wrap-cookies)
      (electric-ring/wrap-reject-stale-client config)
      (wrap-params)))

(defn get-modules [manifest-path]
  (when-let [manifest (io/resource manifest-path)]
    (let [manifest-folder (when-let [folder-name (second (rseq (str/split manifest-path #"\/")))]
                            (str "/" folder-name "/"))]
      (->> (slurp manifest)
           (edn/read-string)
           (reduce (fn [r module]
                     (assoc r (keyword "hyperfiddle.client.module" (name (:name module)))
                            (str manifest-folder (:output-name module))))
                   {})))))

(defn template
  "In string template `<div>$:foo/bar$</div>`, replace all instances of $key$
  with target specified by map `m`."
  [t m]
  (reduce-kv (fn [acc k v] (str/replace acc (str "$" k "$") (str v))) t m))

(defn wrap-index-page
  "Serve index.html with injected javascript modules from manifest.edn."
  [next-handler config]
  (fn [ring-req]
    (if-let [response (res/resource-response (str (check string? (:resources-path config)) "/index.html"))]
      (if-let [bag (merge config (get-modules (check string? (:manifest-path config))))]
        (-> (res/response (template (slurp (:body response)) bag))
            (res/content-type "text/html")
            (res/header "Cache-Control" "no-store")
            (res/header "Last-Modified" (get-in response [:headers "Last-Modified"])))
        (-> (res/not-found (pr-str ::missing-shadow-build-manifest))
            (res/content-type "text/plain")))
      (next-handler ring-req))))

(defn not-found-handler [_ring-request]
  (-> (res/not-found "404 Not Found")
      (res/content-type "text/plain")))

(defn http-middleware [config]
  (-> not-found-handler
      (wrap-index-page config)
      (wrap-resource (:resources-path config))
      (wrap-content-type)))

(defn middleware [config entrypoint]
  (-> (http-middleware config)
      (electric-websocket-middleware config entrypoint)))

(defn- add-gzip-handler!
  [server]
  (.setHandler server
    (doto (GzipHandler.)
      (.setMinGzipSize 1024)
      (.setHandler (.getHandler server)))))

(defn- configure-websocket!
  [server]
  (JettyWebSocketServletContainerInitializer/configure
    (.getHandler server)
    (reify JettyWebSocketServletContainerInitializer$Configurator
      (accept [_this _servletContext wsContainer]
        (.setIdleTimeout wsContainer (java.time.Duration/ofSeconds 60))
        (.setMaxBinaryMessageSize wsContainer (* 100 1024 1024))
        (.setMaxTextMessageSize wsContainer (* 100 1024 1024))))))

(defn start-server! [entrypoint
                     {:keys [port host]
                      :or   {port 8080, host "0.0.0.0"}
                      :as   config}]
  (let [server (ring/run-jetty (middleware config entrypoint)
                 (merge {:port         port
                         :join?        false
                         :configurator (fn [server]
                                         (configure-websocket! server)
                                         (add-gzip-handler! server))}
                        config))]
    (log/info "⚡ Electric Pulse server running at:" (str "http://" host ":" (-> server (.getConnectors) first (.getPort))))
    server))
