package com.puneet.copilot.ai.tools;


import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.ai.context.ConversationContextHolder;
import com.puneet.copilot.intelligence.parser.LanguageParser;
import com.puneet.copilot.intelligence.registry.LanguageParserRegistry;
import com.puneet.copilot.knowledge.service.RepositoryKnowledgeService;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeSymbolInfo;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
@Slf4j
public class ReadFileTool {

    private final LanguageParserRegistry parserRegistry;

    private final RepositoryKnowledgeService repositoryKnowledgeService;

    private final AgentExecution execution;

    public ReadFileTool( LanguageParserRegistry parserRegistry,
                         RepositoryKnowledgeService repositoryKnowledgeService,
                         AgentExecution execution ) {
        this.parserRegistry = parserRegistry;
        this.repositoryKnowledgeService = repositoryKnowledgeService;
        this.execution = execution;
    }

    @Tool("""
            Read the complete contents of a repository file.

            Use this when the user asks:
            - show a file
            - display a file
            - open a file
            - read a file
            - inspect an entire file
            """)
    public String readFile( String fileName ) throws IOException {

        log.info("read file tool is called");
        String repositoryId = ConversationContextHolder.get().repositoryId();

        Path path = Paths.get("uploads", repositoryId, fileName);

        return Files.readString(path);

    }

    @Tool("""
            Read the complete source code of a Java class.
            Use when the user asks:
            - explain class
            - show class
            - inspect class
            """)
    public String readClass( String className ) throws IOException {

        log.info("ReadClassTool class={}", className);
        execution.record(
                AgentTool.READ_CLASS,
                "Reading '" + className + ".java'"
        );

        String repositoryId = ConversationContextHolder.get().repositoryId();

        CodeSymbolInfo symbol = repositoryKnowledgeService.findClass(repositoryId, className);

        Path path = Paths.get(symbol.sourceFile());

        LanguageParser parser =
                parserRegistry.resolve(path)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "No parser found for " + path));

        return parser.extractClass(path, className).orElseThrow();
    }


    @Tool("""
            Read the complete source code of a Java method.
            Use when the user asks:
            - explain method
            - show method
            - inspect method
            """)
    public String readMethod( String className, String methodName ) throws IOException {

        log.info("ReadMethodTool class={} method={}",
                className,
                methodName);

        String repositoryId = ConversationContextHolder.get().repositoryId();

        CodeSymbolInfo symbol = repositoryKnowledgeService.findClass(repositoryId, className);

        Path path = Paths.get(symbol.sourceFile());

        LanguageParser parser =
                parserRegistry.resolve(path)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "No parser found for " + path));

        return parser.extractMethod(path, className, methodName).orElseThrow();
    }


}
