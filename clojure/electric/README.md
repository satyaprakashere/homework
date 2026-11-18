# ⚡ Electric Pulse: Full-Stack Reactive Clojure Application

A modern, full-stack, real-time collaborative workspace and live telemetry dashboard built using **Hyperfiddle Electric Clojure**, **Ring**, **Jetty 11 WebSockets**, and **Bun**.

---

## 🌟 Highlights & Key Features

- **Continuous Reactive Full-Stack Runtime**: Zero REST endpoints, zero GraphQL schemas, zero JSON encoders, zero client-side Redux/Zustand stores. Code transitions between JVM Server and Browser DOM seamlessly in a single unified language.
- **Collaborative Task Kanban / Board**:
  - Live atomic state synchronization across all connected clients via server-side STM atoms.
  - Keyed differential collection diffing using `e/for-by :id`.
  - Upvote counters, completion toggles, creation forms, category tags (`Core`, `Backend`, `UI`, `DevOps`, `Research`), and search filtering.
- **Live Streaming Server Telemetry**:
  - Continuous server heartbeat and wall-clock time streaming over WebSockets.
  - Real-time JVM memory heap usage metrics (Used MB, Total MB, Heap % progress bar) pushed directly from the JVM runtime to browser DOM.
- **Powered by Bun**:
  - Sub-second dependency resolution and ultra-fast package manager for frontend dependencies (`shadow-cljs`).
  - Unified script orchestrator (`bun run dev`, `bun run build`, `bun run start`, `bun run clean`).
- **Responsive Dark-Mode First UI**:
  - Crafted with sleek typography (`Plus Jakarta Sans` & `JetBrains Mono`), animated pulsing live indicators, and interactive cards.

---

## 🏛️ Electric Clojure Architectural Model

Electric Clojure (by Hyperfiddle) compiler splits your program into two coordinated compilation targets:

1. **JVM Server (`Clojure`)**: Executes server logic, queries databases, observes atoms via `(e/watch !state)`, and measures system telemetry.
2. **Browser Client (`ClojureScript`)**: Renders virtual DOM nodes (`hyperfiddle.electric-dom2`), registers UI event listeners (`dom/on "click"`), and tracks local UI state.

```
+-----------------------------------------------------------+
|                      Unified Program                      |
|                  (electric-pulse.main)                    |
+-----------------------------+-----------------------------+
                              |
       +----------------------+----------------------+
       |                                             |
       v                                             v
+-------------------------+               +-------------------------+
|     JVM Server (CLJ)    |               |   Browser Client (CLJS) |
|   - State Atoms         |   WebSocket   |   - Virtual DOM (dom2)  |
|   - System Telemetry    |<=============>|   - Local search & tabs |
|   - Missionary DAG Flow |  Differential |   - Event Handlers      |
+-------------------------+     Stream    +-------------------------+
```

### The Differential Reactive Stream
When a client triggers a mutation (e.g. clicking upvote):
```clojure
(dom/button
  (dom/props {:class "btn btn-vote"})
  (dom/text "▲ " (:votes task))
  (dom/on "click" (e/fn [_e]
                    ;; Directly runs on JVM server:
                    (e/server (state/upvote-task! (:id task))))))
```
1. The client invokes `(e/server (state/upvote-task! id))` across the established WebSocket.
2. The server atomic state `state/!tasks` mutates via `swap!`.
3. The reactive DAG computes the minimal graph differential (delta).
4. The server pushes **only the changed task** over the WebSocket.
5. All connected browser clients reactively re-render only the affected DOM nodes with zero full-page refresh!

---

## 📁 Project Directory Structure

```
homework/clojure/electric/
├── deps.edn                     # Clojure CLI configuration & dependencies
├── package.json                 # Bun package manifests & scripts
├── bun.lock                     # Bun lockfile
├── shadow-cljs.edn              # ClojureScript build configuration
├── .gitignore                   # Workspace exclusion rules
├── resources/
│   └── public/
│       └── electric_pulse/
│           ├── index.html       # HTML entrypoint with module template
│           └── css/
│               └── style.css    # Modern dashboard & kanban styling
├── src/
│   └── electric_pulse/
│       ├── main.cljc            # Electric client/server unified reactive application
│       ├── state.clj            # Server-side state store and telemetry
│       └── server_jetty.clj     # Ring + Jetty WebSocket server adapter
├── src-dev/
│   ├── dev.cljc                 # Development entrypoint (shadow + jetty dev server)
│   ├── user.clj                 # REPL entrypoint
│   └── logback.xml              # Dev logging configuration
├── src-prod/
│   ├── prod.cljc                # Production server & client entrypoints
│   └── logback.xml              # Production logging configuration
├── src-build/
│   └── build.clj                # Clojure tools.build client compilation & uberjar
├── plans/
│   └── electric_fullstack_app.md# Architecture and execution roadmap
└── README.md                    # Comprehensive documentation and guide
```

---

## ⚡ Getting Started with Bun and Clojure

### Prerequisites
- **Java**: OpenJDK 17, 21, or 25+
- **Clojure CLI**: `clojure` / `clj` (v1.11+)
- **Bun**: v1.1+ (`curl -fsSL https://bun.sh/install | bash` or `brew install bun`)

### 1. Install Dependencies
Run `bun install` to install frontend dependencies:
```bash
bun install
```

### 2. Run in Development Mode
Start the live development environment with hot code reloading:
```bash
bun run dev
```
This boots:
1. The **Shadow-CLJS** compiler daemon watching for frontend changes.
2. The **Ring + Jetty 11** HTTP & WebSocket server at `http://localhost:8080`.
3. Open your browser at [http://localhost:8080](http://localhost:8080) to interact with Electric Pulse.

### 3. Production Build
Compile optimized frontend JavaScript modules and manifest:
```bash
bun run build
```

### 4. Run Production Server
```bash
bun run start
```

### 5. Build Standalone Uberjar
To package the entire full-stack application into a single self-contained runnable JAR:
```bash
bun run build:uberjar
java -cp target/electric-pulse.jar clojure.main -m prod
```

### 6. Clean Artifacts
```bash
bun run clean
```

---

## 🧩 Core Concepts in Electric Pulse

### 1. Server State & Telemetry (`src/electric_pulse/state.clj`)
Contains thread-safe Clojure STM atoms (`!tasks`, `!next-id`) and queries JVM runtime memory and clock statistics via `ManagementFactory`.

### 2. WebSocket & Resource Pipeline (`src/electric_pulse/server_jetty.clj`)
Implements Ring middleware that handles:
- Static asset serving from classpath (`resources/public/electric_pulse`).
- HTML templating injecting the client bundle hash from `manifest.edn`.
- WebSocket upgrade negotiation configured for 60s idle timeouts and 100MB message frames.

### 3. Unified Reactive Component (`src/electric_pulse/main.cljc`)
- `#?(:cljs ...)` defines reactive client atoms for search queries (`!search`) and filter tabs (`!filter`).
- `(e/watch state/!tasks)` binds reactive flow from the server.
- `(e/for-by :id [task filtered] (TaskCard. task))` renders keyed differential cards.
- Server mutations occur in-line: `(e/server (state/toggle-task! id))` or `(e/server (state/add-task! title tag))`.

---

## 🛡️ Invariant Compliance
- **Zero-Telemetry**: No external trackers, third-party analytics, or cloud auth providers.
- **Go Scripts Allowed / No Python**: Automated tasks use Go or standard Bun/Clojure CLI.
- **Atomic Git Commits**: Explicit project scoping following monorepo guidelines.
