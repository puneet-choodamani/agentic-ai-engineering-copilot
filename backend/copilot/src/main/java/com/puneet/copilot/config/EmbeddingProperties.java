package com.puneet.copilot.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashSet;
import java.util.Set;

@ConfigurationProperties(prefix = "copilot.ingestion.embedding")
@Getter
@Setter
public class EmbeddingProperties {

    private Set<String> enabledExtensions = new HashSet<>();
}