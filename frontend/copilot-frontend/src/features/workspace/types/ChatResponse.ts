import type { AgentStep } from "./AgentStep";

export interface ChatResponse {

    conversationId : String;
    answer: string;

    steps : AgentStep[];
}