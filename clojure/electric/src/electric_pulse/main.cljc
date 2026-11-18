(ns electric-pulse.main
  (:require
   [clojure.string :as str]
   [hyperfiddle.electric :as e]
   [hyperfiddle.electric-dom2 :as dom]
   #?(:clj [electric-pulse.state :as state])))

#?(:cljs (defonce !filter (atom "all")))
#?(:cljs (defonce !search (atom "")))
#?(:cljs (defonce !new-title (atom "")))
#?(:cljs (defonce !new-tag (atom "Core")))

(def tags ["Core" "Backend" "UI" "DevOps" "Research"])

(e/defn TaskCard [task]
  (e/client
    (let [id (:id task)
          done? (:done task)
          title (:title task)
          tag (:tag task)
          votes (:votes task)
          created-at (:created-at task)]
      (dom/div
        (dom/props {:class (str "task-card" (when done? " task-card-done"))})
        (dom/div
          (dom/props {:class "task-left"})
          ;; Checkbox
          (dom/input
            (dom/props {:type "checkbox"
                        :class "task-checkbox"
                        :checked done?})
            (dom/on "change" (e/fn [_e]
                               (e/server (state/toggle-task! id))))))

        (dom/div
          (dom/props {:class "task-body"})
          (dom/div
            (dom/props {:class (str "task-title" (when done? " task-title-completed"))})
            (dom/text title))
          (dom/div
            (dom/props {:class "task-meta"})
            (dom/span
              (dom/props {:class (str "tag-badge tag-" (str/lower-case tag))})
              (dom/text tag))
            (dom/span
              (dom/props {:class "task-date"})
              (dom/text "• " created-at))))

        (dom/div
          (dom/props {:class "task-actions"})
          ;; Upvote button
          (dom/button
            (dom/props {:class "btn btn-vote" :title "Upvote task"})
            (dom/text "▲ " votes)
            (dom/on "click" (e/fn [_e]
                              (e/server (state/upvote-task! id)))))

          ;; Delete button
          (dom/button
            (dom/props {:class "btn btn-delete" :title "Delete task"})
            (dom/text "✕")
            (dom/on "click" (e/fn [_e]
                              (e/server (state/delete-task! id))))))))))

(e/defn Main [ring-request]
  (e/server
    (let [tasks (e/watch state/!tasks)
          telemetry (state/system-telemetry)
          total (count tasks)
          completed (count (filter :done tasks))
          pending (- total completed)]
      (e/client
        (let [filter-val (e/watch !filter)
              search-term (e/watch !search)
              curr-title (e/watch !new-title)
              curr-tag (e/watch !new-tag)
              filtered (filter (fn [t]
                                 (let [match-filter (case filter-val
                                                      "active" (not (:done t))
                                                      "done" (:done t)
                                                      true)
                                       match-search (if (str/blank? search-term)
                                                      true
                                                      (str/includes? (str/lower-case (:title t))
                                                                     (str/lower-case search-term)))]
                                   (and match-filter match-search)))
                               tasks)]
          (binding [dom/node js/document.body]
            (dom/div
              (dom/props {:class "app-container"})

              ;; Header
              (dom/header
                (dom/props {:class "app-header"})
                (dom/div
                  (dom/props {:class "brand"})
                  (dom/div (dom/props {:class "logo-icon"}) (dom/text "⚡"))
                  (dom/div
                    (dom/h1 (dom/props {:class "brand-title"}) (dom/text "Electric Pulse"))
                    (dom/p (dom/props {:class "brand-subtitle"})
                           (dom/text "Full-Stack Continuous Reactive Clojure · Bun · WebSocket Stream"))))

                (dom/div
                  (dom/props {:class "header-telemetry"})
                  (dom/div
                    (dom/props {:class "status-pill"})
                    (dom/span (dom/props {:class "pulse-dot"}))
                    (dom/text "Live Stream"))
                  (dom/div
                    (dom/props {:class "server-time-pill"})
                    (dom/text "🕒 " (:server-time telemetry)))))

              ;; Telemetry ribbon
              (dom/section
                (dom/props {:class "metrics-grid"})
                (dom/div
                  (dom/props {:class "metric-card"})
                  (dom/div (dom/props {:class "metric-label"}) (dom/text "Total Tasks"))
                  (dom/div (dom/props {:class "metric-value text-accent"}) (dom/text total)))

                (dom/div
                  (dom/props {:class "metric-card"})
                  (dom/div (dom/props {:class "metric-label"}) (dom/text "In Progress"))
                  (dom/div (dom/props {:class "metric-value text-warning"}) (dom/text pending)))

                (dom/div
                  (dom/props {:class "metric-card"})
                  (dom/div (dom/props {:class "metric-label"}) (dom/text "Completed"))
                  (dom/div (dom/props {:class "metric-value text-success"}) (dom/text completed)))

                (dom/div
                  (dom/props {:class "metric-card"})
                  (dom/div (dom/props {:class "metric-label"}) (dom/text "JVM Heap Used"))
                  (dom/div (dom/props {:class "metric-value text-info"})
                           (dom/text (:used-mb telemetry) " MB / " (:total-mb telemetry) " MB"))
                  (dom/div
                    (dom/props {:class "progress-bar-bg"})
                    (dom/div
                      (dom/props {:class "progress-bar-fill"
                                  :style {:width (str (:used-pct telemetry) "%")}})))))

              ;; Creation Form
              (dom/section
                (dom/props {:class "panel panel-create"})
                (dom/h2 (dom/props {:class "panel-title"}) (dom/text "Create New Task"))
                (dom/div
                  (dom/props {:class "create-form-row"})
                  (dom/input
                    (dom/props {:type "text"
                                :class "input-text"
                                :placeholder "Enter task title... (Press Enter to submit)"
                                :value curr-title})
                    (dom/on "input" (e/fn [e]
                                      (reset! !new-title (-> e .-target .-value))))
                    (dom/on "keydown" (e/fn [e]
                                        (when (= (.-key e) "Enter")
                                          (let [title (str/trim curr-title)]
                                            (when (seq title)
                                              (e/server (state/add-task! title curr-tag))
                                              (reset! !new-title "")))))))

                  (dom/select
                    (dom/props {:class "select-tag" :value curr-tag})
                    (dom/on "change" (e/fn [e]
                                       (reset! !new-tag (-> e .-target .-value))))
                    (e/for [t tags]
                      (dom/option (dom/props {:value t}) (dom/text t))))

                  (dom/button
                    (dom/props {:class "btn btn-primary"})
                    (dom/text "+ Add Task")
                    (dom/on "click" (e/fn [_e]
                                      (let [title (str/trim curr-title)]
                                        (when (seq title)
                                          (e/server (state/add-task! title curr-tag))
                                          (reset! !new-title ""))))))))

              ;; Filter & Search Controls
              (dom/section
                (dom/props {:class "controls-bar"})
                (dom/div
                  (dom/props {:class "filter-tabs"})
                  (dom/button
                    (dom/props {:class (str "tab-btn" (when (= filter-val "all") " active"))})
                    (dom/text "All (" total ")")
                    (dom/on "click" (e/fn [_e] (reset! !filter "all"))))
                  (dom/button
                    (dom/props {:class (str "tab-btn" (when (= filter-val "active") " active"))})
                    (dom/text "Active (" pending ")")
                    (dom/on "click" (e/fn [_e] (reset! !filter "active"))))
                  (dom/button
                    (dom/props {:class (str "tab-btn" (when (= filter-val "done") " active"))})
                    (dom/text "Completed (" completed ")")
                    (dom/on "click" (e/fn [_e] (reset! !filter "done")))))

                (dom/div
                  (dom/props {:class "search-box"})
                  (dom/input
                    (dom/props {:type "text"
                                :class "input-search"
                                :placeholder "🔍 Filter tasks..."
                                :value search-term})
                    (dom/on "input" (e/fn [e]
                                      (reset! !search (-> e .-target .-value))))))

                (when (pos? completed)
                  (dom/button
                    (dom/props {:class "btn btn-outline-danger"})
                    (dom/text "Clear Completed")
                    (dom/on "click" (e/fn [_e]
                                      (e/server (state/clear-completed!)))))))

              ;; Task List
              (dom/section
                (dom/props {:class "task-list-section"})
                (if (empty? filtered)
                  (dom/div
                    (dom/props {:class "empty-state"})
                    (dom/div (dom/props {:class "empty-icon"}) (dom/text "📭"))
                    (dom/h3 (dom/props {:class "empty-title"}) (dom/text "No tasks found"))
                    (dom/p (dom/props {:class "empty-subtitle"})
                           (dom/text "Try clearing search filters or add a new task above.")))
                  (dom/div
                    (dom/props {:class "task-list"})
                    (e/for-by :id [task filtered]
                      (TaskCard. task)))))

              ;; Architecture Info Card
              (dom/footer
                (dom/props {:class "app-footer"})
                (dom/div
                  (dom/props {:class "arch-badge"})
                  (dom/text "ARCHITECTURE: ZERO-BOILERPLATE FULL-STACK REACTIVITY"))
                (dom/p
                  (dom/props {:class "arch-desc"})
                  (dom/text "Electric Clojure synchronizes JVM server state (`e/server`) directly to client DOM nodes (`e/client`) across continuous WebSockets. All mutations, differential dataflows, and system telemetry resolve without REST endpoints or manual serializers."))
                (dom/div
                  (dom/props {:class "footer-tags"})
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Clojure 1.12"))
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Electric v2"))
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Missionary DAG"))
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Jetty WebSocket"))
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Bun v1.4"))
                  (dom/span (dom/props {:class "mini-tag"}) (dom/text "Shadow-CLJS")))))))))))
