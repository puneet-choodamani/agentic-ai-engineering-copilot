package com.puneet.copilot.shared.dto;

import com.puneet.copilot.knowledge.entity.SymbolType;

public record CodeSymbolInfo(
        String name,
        String packageName,
        SymbolType type,
        String sourceFile
) {}