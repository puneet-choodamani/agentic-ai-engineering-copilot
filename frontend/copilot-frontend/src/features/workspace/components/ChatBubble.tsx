import { Box, Paper, Typography } from "@mui/material";
import type { ChatMessage } from "../types/ChatMessage";
import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";
import AIActivity from "./AIActivity";
import MermaidDiagram from "./MermaidDiagram";
import { Prism as SyntaxHighlighter } from "react-syntax-highlighter";
import { oneDark } from "react-syntax-highlighter/dist/esm/styles/prism";


interface Props {
    message: ChatMessage
}


export default function ChatBubble({ message }: Props) {

    const isUser = message.role === "user";

    return (

        <Box
            sx={{
                display: "flex",
                justifyContent: isUser ? "flex-end" : "flex-start",
                mb: 2,
            }}>
            <Paper
                sx={{
                    p: 2,
                    maxWidth: "75%",
                    bgcolor: isUser ? "primary.main" : "grey.100",
                    color: isUser ? "white" : "black",

                    "& p": {
                        margin: "0 0 8px 0",
                    },

                    "& ul": {
                        paddingLeft: 3,
                        margin: 0,
                    },

                    "& li": {
                        marginBottom: 0.5,
                    },

                    "& pre": {
                        overflowX: "auto",
                        p: 1,
                        borderRadius: 1,
                        bgcolor: "#272822",
                    },

                    "& code": {
                        fontFamily: "monospace",
                    }
                }}
            >

                {message.steps && (

                    <AIActivity
                        steps={message.steps}
                    />

                )}
                <ReactMarkdown
                    remarkPlugins={[remarkGfm]}
                    components={{
                        code({ className, children }) {

                            const match = /language-(\w+)/.exec(className || "");
                            const language = match?.[1];

                            const code = String(children).replace(/\n$/, "");

                            if (language === "mermaid") {

                                return (
                                    <MermaidDiagram chart={code} />
                                );

                            }

                            if (!language) {

                                return <code>{children}</code>;

                            }

                            return (
                                <SyntaxHighlighter
                                    language={language}
                                    style={oneDark}
                                    PreTag="div"
                                >
                                    {code}
                                </SyntaxHighlighter>
                            );

                        }
                    }}
                >
                    {message.content}
                </ReactMarkdown>
            </Paper>


        </Box>
    );



}