package com.puneet.copilot.shared.dto;

public record RepositorySummary(
        String name,
        String status,
        int files,
        int segments) {
}