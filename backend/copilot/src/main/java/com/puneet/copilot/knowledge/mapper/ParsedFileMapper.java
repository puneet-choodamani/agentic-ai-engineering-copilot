package com.puneet.copilot.knowledge.mapper;

import com.puneet.copilot.intelligence.model.ParsedClass;
import com.puneet.copilot.intelligence.model.ParsedFile;
import com.puneet.copilot.intelligence.model.ParsedMethod;
import com.puneet.copilot.knowledge.entity.CodeMemberEntity;
import com.puneet.copilot.knowledge.entity.CodeSymbolEntity;
import com.puneet.copilot.knowledge.entity.SourceFileEntity;
import com.puneet.copilot.knowledge.entity.SymbolType;
import com.puneet.copilot.knowledge.entity.MemberType;
import com.puneet.copilot.intelligence.model.ParsedParameter;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Component
public class ParsedFileMapper {
    public SourceFileEntity toSourceFile( String repositoryId, ParsedFile parsedFile ) {

        SourceFileEntity entity =
                new SourceFileEntity();
        entity.setRepositoryId(repositoryId);
        entity.setRelativePath(parsedFile.relativePath());
        entity.setLanguage(parsedFile.language());
        entity.setIndexedAt(LocalDateTime.now());
        return entity;
    }


    public CodeSymbolEntity toCodeSymbol( SourceFileEntity file, ParsedClass clazz ) {


        CodeSymbolEntity entity =
                new CodeSymbolEntity();
        entity.setSourceFile(file);
        entity.setName(clazz.name());
        entity.setPackageName(clazz.packageName());
        entity.setSymbolType(
                SymbolType.valueOf(clazz.classType().name()));
        return entity;
    }

    public CodeMemberEntity toCodeMember( CodeSymbolEntity symbol, ParsedMethod method ) {

        CodeMemberEntity entity =
                new CodeMemberEntity();
        entity.setSymbol(symbol);

        entity.setName(method.name());

        entity.setMemberType(MemberType.METHOD);

        entity.setReturnType(method.returnType());

        entity.setSignature(buildSignature(method));

        return entity;
    }

    private String buildSignature(
            ParsedMethod method) {

        return method.name()
                + "(" +
                method.parameters()
                        .stream()
                        .map(ParsedParameter::type)
                        .collect(Collectors.joining(","))
                + ")";
    }
}
