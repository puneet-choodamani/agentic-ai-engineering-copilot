import { Paper, Typography } from "@mui/material";
import { useState , useEffect} from "react";

import ChatInput from "./ChatInput";
import ChatMessageList from "./ChatMessageList";

import type { ChatMessage } from "../types/ChatMessage";
import { useChat } from "../hooks/useChat";
import { useParams } from "react-router-dom";


interface Props {
draftPrompt: string;

}
export default function ChatPanel({  draftPrompt}: Props) {

    const [messages, setMessages] =
        useState<ChatMessage[]>([]);
    const [conversationId, setConversationId] =
        useState<string>();
    const chatMutation = useChat();
    const [isThinking, setIsThinking] = useState(false);

    const { repositoryId } = useParams();
    const handleSend = (question: string) => {

        setIsThinking(true);

        // Add user message immediately
        setMessages(previous => [

            ...previous,

            {
                id: crypto.randomUUID(),
                role: "user",
                content: question,
            }

        ]);

        chatMutation.mutate(
            {
                repositoryId: repositoryId!,
                conversationId,
                question,
            },
            {
                onSuccess: (response) => {

                    setConversationId(response.conversationId);

                    setMessages(previous => [

                        ...previous,

                        {
                            id: crypto.randomUUID(),
                            role: "assistant",
                            content: response.answer,
                            steps: response.steps
                        }

                    ]);
                    console.log("Response", response);
                    setIsThinking(false);

                },

                onError: () => {

                    setMessages(previous => [

                        ...previous,

                        {
                            id: crypto.randomUUID(),
                            role: "assistant",
                            content: "Sorry, something went wrong.",
                        }

                    ]);
                    setIsThinking(false);

                }

            }
        );

    };


    console.log(messages);
    return (

        <Paper
            sx={{
                flexGrow: 1,
                display: "flex",
                flexDirection: "column",
                p: 2,
            }}
        >

            <Typography
                variant="h6"
                gutterBottom
            >
                AI Engineering Copilot
            </Typography>


            <ChatMessageList
                messages={messages}
                isThinking={isThinking}
            />

            <ChatInput
                onSend={handleSend}
                draftPrompt ={draftPrompt}
            />

        </Paper>

    );

}