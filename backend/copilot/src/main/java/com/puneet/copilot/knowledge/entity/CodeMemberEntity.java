package com.puneet.copilot.knowledge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "code_member")
@Getter
@Setter
public class CodeMemberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "symbol_id")
    private CodeSymbolEntity symbol;

    private String name;

    @Enumerated(EnumType.STRING)
    private MemberType memberType;

    private String returnType;

    private String signature;

    private Integer startLine;

    private Integer endLine;
}
