import { useMutation } from "@tanstack/react-query";

import { chat } from "../api/chatApi";

export function useChat() {

    return useMutation({

        mutationFn: chat,

    });

}