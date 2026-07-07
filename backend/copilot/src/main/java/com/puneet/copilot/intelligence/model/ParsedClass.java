package com.puneet.copilot.intelligence.model;

import java.util.List;

public record ParsedClass(
        String name,
        String packageName,
        ClassType classType,
        List<ParsedMethod> methods,
        List<String> annotations
) {
}
