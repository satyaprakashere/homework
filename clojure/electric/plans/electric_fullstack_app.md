# Plan: Full-Stack Application using Electric Clojure and Bun

## 1. Overview
Create a complete, modern, reactive full-stack application using **Hyperfiddle Electric Clojure** and **Bun** in `homework/clojure/electric`.

Electric Clojure is a full-stack reactive dialect of Clojure that compiles seamlessly across both Clojure (JVM server) and ClojureScript (browser client) within the same expressions. It provides continuous reactivity over WebSockets, removing the need for manual REST/GraphQL APIs, serialization, state management libraries, and cache invalidation.

**Bun** is used as the ultra-fast JavaScript package manager, build runner, and frontend script orchestrator.

## 2. Architecture & Components

### 2.1 Technology Stack
- **Full-Stack Reactive Language**: Hyperfiddle Electric Clojure (`com.hyperfiddle/electric`)
- **Backend Runtime**: Clojure 1.12 on JVM (OpenJDK) with Ring and Jetty WebSocket adapter
- **Frontend Compiler**: ClojureScript with `shadow-cljs`
- **Frontend Tooling & Task Runner**: Bun (v1.4+) for package management (`package.json`, `bun.lock`) and script orchestration (`bun run dev`, `bun run build`, `bun run start`, `bun run clean`)
- **Styling**: Modern, responsive dark-mode first CSS system styled for dashboard and Kanban task management

### 2.2 Application Design: "Electric Pulse"
A real-time collaborative workspace & live telemetry dashboard showcasing Electric's unique powers:
1. **Zero-API Collaborative State**:
   - Central server atom storing task items (`id`, `title`, `description`, `status`, `tag`, `votes`, `created-at`).
   - Server-side reactive stream broadcasting updates to all connected browser clients automatically without HTTP polls or manual websocket messages.
2. **Bidirectional Client-Server Transitions**:
   - `e/server` context for server-side persistence, system metrics, and atom mutations.
   - `e/client` context for reactive DOM rendering (`hyperfiddle.electric-dom2`), input capture, client-side filtering, and local UI state.
3. **Live Server Telemetry**:
   - Real-time streaming JVM memory stats (free, total, used heap).
   - Live server wall clock and connected client telemetry.
4. **Interactive Features**:
   - Add new task with category tag (e.g., Core, UI, Backend, Research).
   - Filter by status (All, Active, Completed) and search query.
   - Upvote / like tasks with instant cross-client synchronization.
   - Toggle completion status and delete tasks.

## 3. Directory Layout
```
homework/clojure/electric/
├── deps.edn                     # Clojure CLI configuration & dependencies
├── package.json                 # Bun package manifests & scripts
├── bun.lock                     # Bun lockfile
├── shadow-cljs.edn              # ClojureScript build configuration
├── resources/
│   └── public/
│       └── electric_starter_app/
│           ├── index.html       # HTML entrypoint with module template
│           └── css/
│               └── style.css    # Clean modern dashboard & kanban styling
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

## 4. Implementation Steps
1. Create `deps.edn` with Electric v2, Ring, Jetty, Clojure, and ClojureScript.
2. Initialize Bun project with `package.json` specifying scripts (`dev`, `build`, `start`, `clean`) and dependencies (`shadow-cljs`).
3. Run `bun install` to generate `bun.lock`.
4. Configure `shadow-cljs.edn` targeting browser build with dev and prod modules.
5. Create `resources/public/electric_starter_app/index.html` and `css/style.css`.
6. Implement server state and telemetry in `src/electric_pulse/state.clj`.
7. Implement Ring Jetty WebSocket server in `src/electric_pulse/server_jetty.clj`.
8. Implement the Electric reactive full-stack program in `src/electric_pulse/main.cljc`.
9. Setup dev workflow (`src-dev/dev.cljc`, `src-dev/user.clj`, `src-dev/logback.xml`).
10. Setup production build pipeline (`src-prod/prod.cljc`, `src-build/build.clj`).
11. Verify compilation and execution.
12. Write comprehensive `README.md`.
13. Commit atomically with explicit project details scoping `homework/clojure/electric`.
