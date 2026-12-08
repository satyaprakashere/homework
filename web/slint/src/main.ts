import * as slint from "slint-ui";
import { EventRouter } from "./event_router";
import { MemoryStore } from "./memory_store";
import { ReasonEngine } from "./reason_engine";
import type { SlintChatWindowInstance } from "./types";

interface LoadedChatModule {
    ChatWindow: new () => SlintChatWindowInstance;
}

/**
 * Ahankara / Turiya (अहङ्कार / तुरीय): Application entrypoint and lifecycle supervisor.
 */
async function startChatApplication(): Promise<void> {
    const uiModuleUrl = new URL("../ui/chat_window.slint", import.meta.url);
    const loadedModule = slint.loadFile(uiModuleUrl) as unknown as LoadedChatModule;
    const chatWindowInstance = new loadedModule.ChatWindow();

    const memoryStore = new MemoryStore();
    const reasonEngine = new ReasonEngine();
    const eventRouter = new EventRouter(chatWindowInstance, memoryStore, reasonEngine);

    eventRouter.attachHandlers();
    chatWindowInstance.show();

    await slint.runEventLoop();
}

startChatApplication().catch((applicationError: unknown) => {
    console.error("Failed to start Samvada Slint chat application:", applicationError);
    process.exit(1);
});
