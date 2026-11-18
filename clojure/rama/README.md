# Rama Clojure Laboratory (`homework/clojure/rama`)

This project demonstrates distributed stream processing, persistent partitioned state (PState), and path-based nested data transformations using **Red Planet Labs Rama** and **Specter** in Clojure.

---

## 🚀 Overview

- **`main.clj`**: Implements a complete word-count stream topology on Rama:
  - Defines a module (`WordCountModule`) with a random-partitioned input depot (`*sentences-depot`).
  - Sets up a stream topology with a partitioned PState (`$$word-counts` mapping `String -> Long`).
  - Ingests sentences, splits words with `clojure.string/split`, explodes tokens via `com.rpl.rama.ops/explode`, hash-partitions streams by word (`|hash`), and compounds counts with `com.rpl.rama.aggs/+count`.
  - Runs in an In-Process Cluster (IPC) environment (`com.rpl.rama.test/create-ipc`) for local execution and queries durable state with `foreign-select-one`.
- **`sample.clj`**: Demonstrates deep nested map and vector transformations comparing idiomatic manual Clojure (`map-vals` / `mapv`) against **Specter / Rama Path** navigators (`transform`, `MAP-VALS`, `ALL`).

---

## 📦 Prerequisites & Dependencies

- **Java**: JDK 21+
- **Clojure CLI (`clj`)**: Configured with Clojure `1.12.4` (exact version required by Rama runtime `1.9.0`).
- **Maven Repository**: Red Planet Labs Nexus releases (`https://nexus.redplanetlabs.com/repository/maven-public-releases`).

### Maven Local Cache Note

Because Red Planet Labs' Maven repository throttles individual connections (~80-120 KB/s), larger artifacts like `com.rpl/rama:1.9.0` (114 MB) and `com.rpl/rama-shaded-deps:11.0.0` (25 MB) should be cached in `~/.m2/repository/com/rpl/`.

---

## 🛠️ Usage

### 1. Run the Rama Stream Processing Module (Word Count)

```bash
clj -M:word-count
# or directly:
clj -M main.clj
```

**Expected Output:**
```text
Count for 'hello': 2
Count for 'rama': 1
Count for 'world': 2
```

### 2. Run the Specter / Rama Path Transformation

```bash
clj -M:sample
# or directly:
clj -M sample.clj
```

**Expected Output:**
```text
Manual Clojure transformation:
{:a [{:aa 1, :bb 3} {:cc 3}], :b [{:dd 5}]}

Specter (Rama Path) transformation:
{:a [{:aa 1, :bb 3} {:cc 3}], :b [{:dd 5}]}
```
