# संवाद (Samvāda) — Slint TypeScript Chat App

A local-first, zero-telemetry desktop chat application built with the **Slint** declarative UI framework (`slint-ui`) and **TypeScript** running on **Bun**.

## Features
- **Declarative Slint UI (`ui/chat_window.slint`)**: Native desktop window with a dark slate & saffron theme, multi-channel sidebar, message history viewport with distinct incoming/outgoing bubbles, and a composer supporting both `Enter` key submission and button click.
- **Multi-Channel Conversations**: Switch between pre-configured channels (**शास्त्रार्थ**, **मित्र संवाद**, **पञ्चाङ्ग सहायता**) with independent message histories.
- **Deterministic Local Reply Engine**: Validates outgoing messages (non-empty, max 2000 characters) and generates channel-aware local responses so the chat loop works offline without external services.
- **Clear History**: Clear the active channel's message history from the header bar.

## Architecture (सांख्य एवं वेदान्त Cognitive Model)
| Module | Role | Description |
| :--- | :--- | :--- |
| `src/main.ts` | अहङ्कार / तुरीय | Application entrypoint, `slint.loadFile`, and native event loop (`slint.runEventLoop`). |
| `src/memory_store.ts` | चित्त | Associative memory store managing channel histories and reactive `slint.ArrayModel` instances. |
| `src/reason_engine.ts` | बुद्धि | Message validation and deterministic contextual reply generation. |
| `src/event_router.ts` | मनस् | Connects Slint UI callbacks (`send_message_requested`, `channel_selected`, `clear_channel_requested`) to `MemoryStore` and `ReasonEngine`. |
| `src/types.ts` | — | Explicit TypeScript interfaces for domain records and Slint structs. |
| `ui/chat_window.slint` | बाह्यकरण | Declarative Slint UI components and layout. |

## Prerequisites
- [Node.js](https://nodejs.org/) (`>= 22.6`, native TypeScript execution & full `libuv` support for `slint.runEventLoop()`)
- [Bun](https://bun.sh/) (`>= 1.0`, used for package installation and `bun test`)

> **Note**: Bun currently panics on `uv_backend_fd` when `slint.runEventLoop()` runs, so `bun run start` delegates execution to Node.js (`node src/main.ts`).

## Running the App
```bash
bun install
bun run start
```

## Verification
```bash
bun run typecheck
bun test
```
