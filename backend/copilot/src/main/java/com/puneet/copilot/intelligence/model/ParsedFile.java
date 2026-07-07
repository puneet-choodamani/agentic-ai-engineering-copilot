package com.puneet.copilot.intelligence.model;

import java.util.List;
import java.util.Map;

public record ParsedFile(
        String language,
        String relativePath,
        List<ParsedClass> classes,
        List<String> imports,
        Map<String , Object> metaData
) {
}
