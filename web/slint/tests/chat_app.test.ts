import { describe, expect, test } from "bun:test";
import * as slint from "slint-ui";
import { EventRouter } from "../src/event_router.ts";
import { MemoryStore } from "../src/memory_store.ts";
import { ReasonEngine } from "../src/reason_engine.ts";
import type { SlintChatWindowInstance } from "../src/types.ts";

describe("ReasonEngine", () => {
    const reasonEngine = new ReasonEngine();

    test("rejects empty or whitespace-only messages", () => {
        const emptyResult = reasonEngine.validateOutgoingMessage("   ");
        expect(emptyResult.isValid).toBe(false);
        expect(emptyResult.rejectionReason).toBeDefined();
    });

    test("accepts and trims valid messages", () => {
        const validResult = reasonEngine.validateOutgoingMessage("  नमस्ते आचार्य  ");
        expect(validResult.isValid).toBe(true);
        expect(validResult.normalizedText).toBe("नमस्ते आचार्य");
    });

    test("generates channel-aware contextual replies", () => {
        const replyText = reasonEngine.generateContextualReply(
            {
                channelIdentifier: "shastrartha",
                channelTitle: "शास्त्रार्थ",
                channelSubtitle: "वैदिक एवं दार्शनिक संवाद",
                personaName: "आचार्य",
            },
            "सत्यं वद"
        );
        expect(replyText).toContain("सत्यं वद");
    });
});

describe("MemoryStore", () => {
    test("switches channels and appends messages to active model", () => {
        const memoryStore = new MemoryStore();
        expect(memoryStore.getActiveChannel().channelIdentifier).toBe("shastrartha");

        const switched = memoryStore.selectChannel("mitra");
        expect(switched).toBe(true);
        expect(memoryStore.getActiveChannel().channelIdentifier).toBe("mitra");

        const initialCount = memoryStore.activeMessageModel.length;
        memoryStore.appendMessage("mitra", {
            senderName: "आप",
            messageText: "नमस्ते मित्र",
            timestampText: "14:30",
            isOutgoing: true,
        });
        expect(memoryStore.activeMessageModel.length).toBe(initialCount + 1);
    });

    test("clears active channel messages", () => {
        const memoryStore = new MemoryStore();
        expect(memoryStore.activeMessageModel.length).toBeGreaterThan(0);
        memoryStore.clearActiveChannelMessages();
        expect(memoryStore.activeMessageModel.length).toBe(0);
    });
});

describe("Slint UI compilation and EventRouter wiring", () => {
    test("loads ui/chat_window.slint and wires EventRouter without errors", () => {
        const uiModuleUrl = new URL("../ui/chat_window.slint", import.meta.url);
        const loadedModule = slint.loadFile(uiModuleUrl) as unknown as {
            ChatWindow: new () => SlintChatWindowInstance;
        };
        const chatWindowInstance = new loadedModule.ChatWindow();

        const memoryStore = new MemoryStore();
        const reasonEngine = new ReasonEngine();
        const eventRouter = new EventRouter(chatWindowInstance, memoryStore, reasonEngine);

        eventRouter.attachHandlers();
        expect(chatWindowInstance.active_channel_title).toBe("शास्त्रार्थ");

        const initialMessageCount = memoryStore.activeMessageModel.length;
        chatWindowInstance.send_message_requested("नमस्ते");
        expect(memoryStore.activeMessageModel.length).toBe(initialMessageCount + 2);
    });
});
