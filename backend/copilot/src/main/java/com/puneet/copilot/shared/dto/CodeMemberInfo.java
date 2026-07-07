package com.puneet.copilot.shared.dto;

import com.puneet.copilot.knowledge.entity.MemberType;

public record CodeMemberInfo(
        String name,
        MemberType type,
        String returnType,
        String signature
) {}