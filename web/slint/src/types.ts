/**
 * Core domain types for the Samvada Slint chat application.
 */

export interface ChatMessageRecord {
    readonly senderName: string;
    readonly messageText: string;
    readonly timestampText: string;
    readonly isOutgoing: boolean;
}

export interface SlintChatMessageData {
    sender_name: string;
    message_text: string;
    timestamp_text: string;
    is_outgoing: boolean;
}

export interface ConversationChannelRecord {
    readonly channelIdentifier: string;
    readonly channelTitle: string;
    readonly channelSubtitle: string;
    readonly personaName: string;
}

export interface SlintChannelSummaryData {
    channel_identifier: string;
    channel_title: string;
    channel_subtitle: string;
    is_selected: boolean;
}

export interface MessageValidationResult {
    readonly isValid: boolean;
    readonly normalizedText: string;
    readonly rejectionReason?: string;
}

export interface SlintChatWindowInstance {
    channel_list: unknown;
    active_messages: unknown;
    active_channel_title: string;
    active_channel_subtitle: string;
    draft_message_text: string;
    status_banner_text: string;
    send_message_requested: (submittedText: string) => void;
    channel_selected: (channelIdentifier: string) => void;
    clear_channel_requested: () => void;
    show: () => void;
}
