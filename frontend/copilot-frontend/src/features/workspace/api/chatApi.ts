import client from "../../../api/client";

import type { ChatRequest } from "../types/ChatRequest";
import type { ChatResponse } from "../types/ChatResponse";

export async function chat(
    request: ChatRequest
): Promise<ChatResponse> {

    const response = await client.post(
        "/v2/chat",
        request
    );

    return response.data;

}