import type { ConversationChannelRecord, MessageValidationResult } from "./types.ts";

const MAXIMUM_MESSAGE_LENGTH = 2000;

/**
 * Buddhi (बुद्धि): Deterministic reason engine responsible for validating outgoing
 * messages and synthesizing contextual local-first replies.
 */
export class ReasonEngine {
    /**
     * Validates and normalizes user-submitted message text.
     */
    public validateOutgoingMessage(rawMessageText: string): MessageValidationResult {
        const trimmedText = rawMessageText.trim();
        if (trimmedText.length === 0) {
            return {
                isValid: false,
                normalizedText: "",
                rejectionReason: "रिक्त सन्देश प्रेषित नहीं किया जा सकता।",
            };
        }

        if (trimmedText.length > MAXIMUM_MESSAGE_LENGTH) {
            return {
                isValid: false,
                normalizedText: "",
                rejectionReason: "सन्देश की सीमा २००० अक्षरों से अधिक है।",
            };
        }

        return {
            isValid: true,
            normalizedText: trimmedText,
        };
    }

    /**
     * Generates a deterministic, channel-aware response for the local chat loop.
     */
    public generateContextualReply(
        channelRecord: ConversationChannelRecord,
        incomingUserMessage: string
    ): string {
        const lowerCaseText = incomingUserMessage.toLowerCase();

        if (lowerCaseText.includes("नमस्ते") || lowerCaseText.includes("namaste") || lowerCaseText.includes("hello")) {
            return `नमस्ते! ${channelRecord.channelTitle} कक्ष में आपका स्वागत है।`;
        }

        if (lowerCaseText.includes("समय") || lowerCaseText.includes("time")) {
            const currentClock = new Date().toLocaleTimeString("en-IN", {
                hour: "2-digit",
                minute: "2-digit",
            });
            return `वर्तमान स्थानीय समय ${currentClock} है।`;
        }

        switch (channelRecord.channelIdentifier) {
            case "shastrartha":
                return `अति सुन्दर विचार: "${incomingUserMessage}"। प्रमाण एवं तर्क के साथ आगे बढ़ें।`;
            case "panchanga":
                return `पञ्चाङ्ग गणक ने आपका प्रश्न प्राप्त किया: "${incomingUserMessage}"।`;
            case "mitra":
            default:
                return `प्राप्त हुआ: "${incomingUserMessage}" — धन्यवाद!`;
        }
    }
}
