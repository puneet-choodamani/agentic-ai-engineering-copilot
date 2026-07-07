package com.puneet.copilot.knowledge.service;


import com.puneet.copilot.intelligence.model.ParsedClass;
import com.puneet.copilot.intelligence.model.ParsedFile;
import com.puneet.copilot.intelligence.model.ParsedMethod;
import com.puneet.copilot.knowledge.entity.CodeMemberEntity;
import com.puneet.copilot.knowledge.entity.CodeSymbolEntity;
import com.puneet.copilot.knowledge.entity.SourceFileEntity;
import com.puneet.copilot.knowledge.mapper.ParsedFileMapper;
import com.puneet.copilot.knowledge.repository.CodeMemberRepository;
import com.puneet.copilot.knowledge.repository.CodeSymbolRepository;
import com.puneet.copilot.knowledge.repository.SourceFileRepository;
import com.puneet.copilot.shared.dto.CodeMemberInfo;
import com.puneet.copilot.shared.dto.CodeSymbolInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class RepositoryKnowledgeService {

    private final SourceFileRepository sourceFileRepository;

    private final CodeSymbolRepository codeSymbolRepository;

    private final CodeMemberRepository codeMemberRepository;

    private final ParsedFileMapper mapper;

    public RepositoryKnowledgeService( SourceFileRepository sourceFileRepository, CodeSymbolRepository codeSymbolRepository
            , ParsedFileMapper mapper, CodeMemberRepository codeMemberRepository ) {
        this.sourceFileRepository = sourceFileRepository;
        this.codeSymbolRepository = codeSymbolRepository;
        this.mapper = mapper;
        this.codeMemberRepository = codeMemberRepository;
    }

    @Transactional
    public void process(
            String repositoryId,
            ParsedFile parsedFile ) {

        SourceFileEntity file =
                mapper.toSourceFile(
                        repositoryId,
                        parsedFile);

        sourceFileRepository.save(file);

        for (ParsedClass clazz : parsedFile.classes()) {

            CodeSymbolEntity symbol =
                    mapper.toCodeSymbol(file, clazz);

            codeSymbolRepository.save(symbol);

            for (ParsedMethod method : clazz.methods()) {

                CodeMemberEntity member =
                        mapper.toCodeMember(symbol, method);

                codeMemberRepository.save(member);
            }
        }
    }

    @Transactional
    public void delete( String repositoryId ) {

        List<SourceFileEntity> files =
                sourceFileRepository.findByRepositoryId(repositoryId);

        for (SourceFileEntity file : files) {

            List<CodeSymbolEntity> symbols =
                    codeSymbolRepository.findBySourceFile(file);

            for (CodeSymbolEntity symbol : symbols) {
                codeMemberRepository.deleteBySymbol(symbol);
            }

            codeSymbolRepository.deleteBySourceFile(file);
        }

        sourceFileRepository.deleteByRepositoryId(repositoryId);
    }


    public CodeSymbolInfo findClass(
            String repositoryId,
            String className ) {

        CodeSymbolEntity codeSymbol = codeSymbolRepository
                .findBySourceFileRepositoryIdAndName(
                        repositoryId,
                        className).get();

        return new CodeSymbolInfo(codeSymbol.getName(), codeSymbol.getPackageName()
                , codeSymbol.getSymbolType(), codeSymbol.getSourceFile().getRelativePath());
    }


    public List<CodeSymbolInfo> listClasses(
            String repositoryId ) {
        log.info("Service repositoryId={}", repositoryId);

        return codeSymbolRepository
                .findBySourceFileRepositoryId(repositoryId).stream().map(codeSymbolEntity -> {
                    return new CodeSymbolInfo(codeSymbolEntity.getName(), codeSymbolEntity.getPackageName(),
                            codeSymbolEntity.getSymbolType(), codeSymbolEntity.getSourceFile().getRelativePath());
                }).toList();
    }


    public CodeMemberInfo findMethod(
            String repositoryId,
            String methodName ) {

        CodeMemberEntity codeMemberEntity = codeMemberRepository
                .findBySymbolSourceFileRepositoryIdAndName(
                        repositoryId,
                        methodName).get();
        return new CodeMemberInfo(codeMemberEntity.getName(),
                codeMemberEntity.getMemberType(), codeMemberEntity.getReturnType()
                , codeMemberEntity.getSignature());

    }

    public List<CodeMemberInfo> listMethods( String repositoryId , String className) {
        return codeMemberRepository.findBySymbolSourceFileRepositoryIdAndSymbolName(repositoryId, className).stream().map(codeMemberEntity -> {
            return new CodeMemberInfo(codeMemberEntity.getName(), codeMemberEntity.getMemberType(), codeMemberEntity.getReturnType()
                    , codeMemberEntity.getSignature());
        }).toList();
    }
}
