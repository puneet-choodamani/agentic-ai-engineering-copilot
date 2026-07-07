import { Box } from "@mui/material";

import ChatBubble from "./ChatBubble";
import type { ChatMessage } from "../types/ChatMessage";

interface Props {
    messages: ChatMessage[];
    isThinking: boolean
}

export default function ChatMessageList({
    messages,
    isThinking
}: Props) {

    return (

        <Box
            sx={{
                flexGrow: 1,
                overflowY: "auto",
                mb: 2,
            }}
        >

            {messages.map(message => (

                <ChatBubble
                    key={message.id}
                    message={message}
                />

            ))}

            {isThinking && (

                <ChatBubble
                    message={{
                        id: "thinking",
                        role: "assistant",
                        content: "Thinking..."
                    }}
                />

            )}

        </Box>

    );

}