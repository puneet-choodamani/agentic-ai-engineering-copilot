package com.puneet.copilot.intelligence.model;

import java.util.List;

public record ParsedMethod(String name,
                           String returnType,
                           List<ParsedParameter> parameters,
                           List<String> annotations) {
}
