(ns electric-pulse.state
  "Server-side state and telemetry for the Electric Pulse application."
  (:import [java.lang.management ManagementFactory]
           [java.time Instant ZoneId]
           [java.time.format DateTimeFormatter]))

(defonce !next-id (atom 100))

(defonce !tasks
  (atom
    [{:id 1
      :title "Establish Electric WebSocket full-stack bridge"
      :tag "Core"
      :done true
      :votes 8
      :created-at "2026-11-18 20:00:00"}
     {:id 2
      :title "Stream reactive JVM memory telemetry over continuous missionary flow"
      :tag "Backend"
      :done true
      :votes 12
      :created-at "2026-11-18 20:15:00"}
     {:id 3
      :title "Harmonize Bun fast packaging with shadow-cljs compiler pipeline"
      :tag "DevOps"
      :done true
      :votes 15
      :created-at "2026-11-18 20:30:00"}
     {:id 4
      :title "Build collaborative multi-user live task board"
      :tag "UI"
      :done false
      :votes 7
      :created-at "2026-11-18 21:00:00"}
     {:id 5
      :title "Deploy zero-boilerplate client-server differential UI synchronizer"
      :tag "Research"
      :done false
      :votes 19
      :created-at "2026-11-18 21:10:00"}]))

(defn now-str []
  (let [formatter (-> (DateTimeFormatter/ofPattern "yyyy-MM-dd HH:mm:ss")
                      (.withZone (ZoneId/systemDefault)))]
    (.format formatter (Instant/now))))

(defn add-task! [title tag]
  (let [trimmed (some-> title str clojure.string/trim)
        category (if (seq tag) tag "Core")]
    (when (seq trimmed)
      (let [id (swap! !next-id inc)]
        (swap! !tasks conj {:id id
                            :title trimmed
                            :tag category
                            :done false
                            :votes 0
                            :created-at (now-str)})))))

(defn toggle-task! [id]
  (swap! !tasks (fn [tasks]
                  (mapv (fn [t]
                          (if (= (:id t) id)
                            (update t :done not)
                            t))
                        tasks))))

(defn delete-task! [id]
  (swap! !tasks (fn [tasks]
                  (filterv #(not= (:id %) id) tasks))))

(defn upvote-task! [id]
  (swap! !tasks (fn [tasks]
                  (mapv (fn [t]
                          (if (= (:id t) id)
                            (update t :votes inc)
                            t))
                        tasks))))

(defn clear-completed! []
  (swap! !tasks (fn [tasks]
                  (filterv #(not (:done %)) tasks))))

(defn system-telemetry []
  (let [rt (Runtime/getRuntime)
        total-mem (/ (.totalMemory rt) 1048576.0)
        free-mem (/ (.freeMemory rt) 1048576.0)
        used-mem (- total-mem free-mem)
        max-mem (/ (.maxMemory rt) 1048576.0)
        uptime-sec (quot (.getUptime (ManagementFactory/getRuntimeMXBean)) 1000)]
    {:used-mb (long used-mem)
     :total-mb (long total-mem)
     :max-mb (long max-mem)
     :used-pct (long (* 100 (/ used-mem total-mem)))
     :uptime-sec uptime-sec
     :server-time (now-str)}))
