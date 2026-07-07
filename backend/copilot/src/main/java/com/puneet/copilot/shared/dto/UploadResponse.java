package com.puneet.copilot.shared.dto;

public record UploadResponse
        (String repositoryId, String repositoryName, int fileCount) {
}
