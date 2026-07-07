
import type { AgentStep } from "./AgentStep";


export interface ChatMessage {


    id: string;

    role: "user" | "assistant";

    content: string;

    steps?: AgentStep[];
}