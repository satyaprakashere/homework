import * as slint from "slint-ui";
import type {
    ChatMessageRecord,
    ConversationChannelRecord,
    SlintChannelSummaryData,
    SlintChatMessageData,
} from "./types.ts";

/**
 * Formats a Date into an explicit 24-hour HH:MM timestamp string.
 */
export function formatTimestamp(targetDate: Date): string {
    const hoursText = String(targetDate.getHours()).padStart(2, "0");
    const minutesText = String(targetDate.getMinutes()).padStart(2, "0");
    return `${hoursText}:${minutesText}`;
}

/**
 * Converts an internal ChatMessageRecord into the snake_case struct expected by Slint.
 */
export function toSlintMessageData(messageRecord: ChatMessageRecord): SlintChatMessageData {
    return {
        sender_name: messageRecord.senderName,
        message_text: messageRecord.messageText,
        timestamp_text: messageRecord.timestampText,
        is_outgoing: messageRecord.isOutgoing,
    };
}

/**
 * Chitta (चित्त): Associative memory substrate managing channels, message histories,
 * and reactive Slint ArrayModel projections.
 */
export class MemoryStore {
    private readonly channelCatalog: ConversationChannelRecord[];
    private readonly messageHistoryByChannel: Map<string, ChatMessageRecord[]>;
    private selectedChannelIdentifier: string;

    public readonly channelListModel: slint.ArrayModel<SlintChannelSummaryData>;
    public readonly activeMessageModel: slint.ArrayModel<SlintChatMessageData>;

    constructor() {
        this.channelCatalog = [
            {
                channelIdentifier: "shastrartha",
                channelTitle: "शास्त्रार्थ",
                channelSubtitle: "वैदिक एवं दार्शनिक संवाद",
                personaName: "आचार्य",
            },
            {
                channelIdentifier: "mitra",
                channelTitle: "मित्र संवाद",
                channelSubtitle: "दैनिक वार्तालाप",
                personaName: "मित्र",
            },
            {
                channelIdentifier: "panchanga",
                channelTitle: "पञ्चाङ्ग सहायता",
                channelSubtitle: "तिथि, नक्षत्र एवं कालगणना",
                personaName: "ज्योतिषी",
            },
        ];

        this.selectedChannelIdentifier = this.channelCatalog[0].channelIdentifier;
        this.messageHistoryByChannel = new Map<string, ChatMessageRecord[]>();

        const initialTimestamp = formatTimestamp(new Date());
        this.messageHistoryByChannel.set("shastrartha", [
            {
                senderName: "आचार्य",
                messageText: "नमस्ते। अद्य कस्मिन् विषये शास्त्रार्थः करणीयः?",
                timestampText: initialTimestamp,
                isOutgoing: false,
            },
        ]);
        this.messageHistoryByChannel.set("mitra", [
            {
                senderName: "मित्र",
                messageText: "नमस्ते मित्र! सर्वं कुशलं खलु?",
                timestampText: initialTimestamp,
                isOutgoing: false,
            },
        ]);
        this.messageHistoryByChannel.set("panchanga", [
            {
                senderName: "ज्योतिषी",
                messageText: "शुभं भवतु। पञ्चाङ्ग-विषये पृच्छतु।",
                timestampText: initialTimestamp,
                isOutgoing: false,
            },
        ]);

        this.channelListModel = new slint.ArrayModel<SlintChannelSummaryData>(
            this.buildChannelSummaries()
        );
        this.activeMessageModel = new slint.ArrayModel<SlintChatMessageData>(
            this.getMessagesForChannel(this.selectedChannelIdentifier).map(toSlintMessageData)
        );
    }

    /**
     * Returns the currently selected channel metadata.
     */
    public getActiveChannel(): ConversationChannelRecord {
        const matchedChannel = this.channelCatalog.find(
            (channelItem) => channelItem.channelIdentifier === this.selectedChannelIdentifier
        );
        return matchedChannel ?? this.channelCatalog[0];
    }

    /**
     * Switches the active channel and refreshes both Slint models.
     */
    public selectChannel(channelIdentifier: string): boolean {
        const targetExists = this.channelCatalog.some(
            (channelItem) => channelItem.channelIdentifier === channelIdentifier
        );
        if (!targetExists) {
            return false;
        }

        this.selectedChannelIdentifier = channelIdentifier;
        this.refreshChannelListModel();
        this.refreshActiveMessageModel();
        return true;
    }

    /**
     * Appends a message to the specified channel and updates the active Slint model if visible.
     */
    public appendMessage(channelIdentifier: string, messageRecord: ChatMessageRecord): void {
        const existingMessages = this.messageHistoryByChannel.get(channelIdentifier) ?? [];
        existingMessages.push(messageRecord);
        this.messageHistoryByChannel.set(channelIdentifier, existingMessages);

        if (channelIdentifier === this.selectedChannelIdentifier) {
            this.activeMessageModel.push(toSlintMessageData(messageRecord));
        }
    }

    /**
     * Clears all messages in the currently active channel.
     */
    public clearActiveChannelMessages(): void {
        this.messageHistoryByChannel.set(this.selectedChannelIdentifier, []);
        this.refreshActiveMessageModel();
    }

    /**
     * Returns a shallow copy of stored messages for a given channel.
     */
    public getMessagesForChannel(channelIdentifier: string): ChatMessageRecord[] {
        return [...(this.messageHistoryByChannel.get(channelIdentifier) ?? [])];
    }

    private buildChannelSummaries(): SlintChannelSummaryData[] {
        return this.channelCatalog.map((channelItem) => ({
            channel_identifier: channelItem.channelIdentifier,
            channel_title: channelItem.channelTitle,
            channel_subtitle: channelItem.channelSubtitle,
            is_selected: channelItem.channelIdentifier === this.selectedChannelIdentifier,
        }));
    }

    private refreshChannelListModel(): void {
        const updatedSummaries = this.buildChannelSummaries();
        while (this.channelListModel.length > 0) {
            this.channelListModel.remove(0, 1);
        }
        for (const summaryItem of updatedSummaries) {
            this.channelListModel.push(summaryItem);
        }
    }

    private refreshActiveMessageModel(): void {
        const channelMessages = this.getMessagesForChannel(this.selectedChannelIdentifier);
        while (this.activeMessageModel.length > 0) {
            this.activeMessageModel.remove(0, 1);
        }
        for (const messageRecord of channelMessages) {
            this.activeMessageModel.push(toSlintMessageData(messageRecord));
        }
    }
}
