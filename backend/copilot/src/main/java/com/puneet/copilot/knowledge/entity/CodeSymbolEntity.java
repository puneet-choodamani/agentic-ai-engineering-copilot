package com.puneet.copilot.knowledge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "code_symbol")
@Getter
@Setter
public class CodeSymbolEntity {


    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String Id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_file_id")
    private SourceFileEntity sourceFile;

    private String name;

    private String packageName;

    @Enumerated(EnumType.STRING)
    private SymbolType symbolType;

    private Integer startLine;

    private Integer endLine;


}
