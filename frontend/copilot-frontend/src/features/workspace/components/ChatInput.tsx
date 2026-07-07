import { Button, Stack, TextField } from "@mui/material";
import { useState, useEffect } from "react";

interface Props {

    onSend: (message: string) => void;

    draftPrompt: string;

}

export default function ChatInput({ onSend, draftPrompt }: Props) {

    const [message, setMessage] = useState("");

    const handleSend = () => {

        if (!message.trim()) {

            return;

        }

        onSend(message);

        setMessage("");

    };

    useEffect(() => {

        if (!draftPrompt) {
            return;
        }

        setMessage(draftPrompt);

    }, [draftPrompt]);

    return (

        <Stack
            direction="row"
            spacing={2}

        >

            <TextField
                fullWidth
                placeholder="Ask anything about the repository..."
                value={message}
                onChange={(e) => setMessage(e.target.value)}
                onKeyDown={(e) => {

                    if (e.key === "Enter") {

                        handleSend();

                    }

                }}
            />

            <Button
                variant="contained"
                onClick={handleSend}
            >
                Send
            </Button>

        </Stack>

    );

}