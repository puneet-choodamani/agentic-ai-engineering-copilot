import { AgentTool } from "./AgentTool";

export interface AgentStep {

    tool: AgentTool;

    description: string;
}