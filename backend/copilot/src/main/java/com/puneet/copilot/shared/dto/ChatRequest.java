package com.puneet.copilot.shared.dto;

public record ChatRequest(

        String repositoryId,

        String conversationId,

        String question

) {
}
