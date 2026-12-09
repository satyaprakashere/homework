import { formatTimestamp, MemoryStore } from "./memory_store.ts";
import { ReasonEngine } from "./reason_engine.ts";
import type { SlintChatWindowInstance } from "./types.ts";

const LOCAL_USER_DISPLAY_NAME = "आप";

/**
 * Manas (मनस्): Sensory-motor event router connecting Slint UI callbacks
 * to MemoryStore (चित्त) and ReasonEngine (बुद्धि).
 */
export class EventRouter {
    private readonly windowInstance: SlintChatWindowInstance;
    private readonly memoryStore: MemoryStore;
    private readonly reasonEngine: ReasonEngine;

    constructor(
        windowInstance: SlintChatWindowInstance,
        memoryStore: MemoryStore,
        reasonEngine: ReasonEngine
    ) {
        this.windowInstance = windowInstance;
        this.memoryStore = memoryStore;
        this.reasonEngine = reasonEngine;
    }

    /**
     * Binds reactive models and registers all Slint UI event callbacks.
     */
    public attachHandlers(): void {
        this.windowInstance.channel_list = this.memoryStore.channelListModel;
        this.windowInstance.active_messages = this.memoryStore.activeMessageModel;
        this.syncActiveChannelHeader();

        this.windowInstance.send_message_requested = (submittedText: string): void => {
            this.handleSendMessage(submittedText);
        };

        this.windowInstance.channel_selected = (channelIdentifier: string): void => {
            this.handleChannelSelection(channelIdentifier);
        };

        this.windowInstance.clear_channel_requested = (): void => {
            this.handleClearChannel();
        };
    }

    private handleSendMessage(submittedText: string): void {
        const validationResult = this.reasonEngine.validateOutgoingMessage(submittedText);
        if (!validationResult.isValid) {
            this.windowInstance.status_banner_text =
                validationResult.rejectionReason ?? "अमान्य सन्देश";
            return;
        }

        const activeChannel = this.memoryStore.getActiveChannel();
        const currentTimestamp = formatTimestamp(new Date());

        this.memoryStore.appendMessage(activeChannel.channelIdentifier, {
            senderName: LOCAL_USER_DISPLAY_NAME,
            messageText: validationResult.normalizedText,
            timestampText: currentTimestamp,
            isOutgoing: true,
        });

        const replyText = this.reasonEngine.generateContextualReply(
            activeChannel,
            validationResult.normalizedText
        );

        this.memoryStore.appendMessage(activeChannel.channelIdentifier, {
            senderName: activeChannel.personaName,
            messageText: replyText,
            timestampText: formatTimestamp(new Date()),
            isOutgoing: false,
        });

        this.windowInstance.status_banner_text = "सक्रिय (स्थानीय)";
    }

    private handleChannelSelection(channelIdentifier: string): void {
        const switchedSuccessfully = this.memoryStore.selectChannel(channelIdentifier);
        if (switchedSuccessfully) {
            this.syncActiveChannelHeader();
            this.windowInstance.status_banner_text = "सक्रिय (स्थानीय)";
        }
    }

    private handleClearChannel(): void {
        this.memoryStore.clearActiveChannelMessages();
        this.windowInstance.status_banner_text = "इतिहास स्वच्छ किया गया";
    }

    private syncActiveChannelHeader(): void {
        const activeChannel = this.memoryStore.getActiveChannel();
        this.windowInstance.active_channel_title = activeChannel.channelTitle;
        this.windowInstance.active_channel_subtitle = activeChannel.channelSubtitle;
    }
}
