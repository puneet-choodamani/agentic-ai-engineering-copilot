package com.puneet.copilot.shared.dto;

import java.util.List;

public record ChatResponse(String conversationId, String answer, List<AgentStep> steps) {
}
