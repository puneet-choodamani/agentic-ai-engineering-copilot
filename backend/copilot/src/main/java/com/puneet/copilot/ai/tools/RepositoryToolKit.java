package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.AgentExecution;
import com.puneet.copilot.shared.dto.AgentTool;
import com.puneet.copilot.shared.dto.CodeMemberInfo;
import com.puneet.copilot.shared.dto.CodeSymbolInfo;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RepositoryToolKit {


    private final FindClassTool findClassTool;

    private final ListClassesTool listClassesTool;

    private final FindMethodTool findMethodTool;

    private final ListMethodsTool listMethodsTool;

    private final AgentExecution execution;

    @Tool("""
            Locate a Java class inside the current repository.

            Use when the user asks:

            - find class
            - locate class
            - where is class
            - explain class
            - inspect class

            Returns repository metadata about the class.
            """)
    public CodeSymbolInfo findClass( String repositoryId, String className ) {

        return findClassTool.findClass(className);
    }

    @Tool("""
            List every Java class in the repository.

            Use this tool when the user asks:

            - list classes
            - show classes
            - what classes exist
            - which classes are present
            - repository structure
            """)
    public List<CodeSymbolInfo> listClasses( String repositoryId ) {

        return listClassesTool.listClasses();
    }

    @Tool("""
            Find a method by name.
              Use when user asks:
                        - find method
                        - locate method
                        - where is method
            """)
    public CodeMemberInfo findMethod( String methodName ) {

        return findMethodTool.findMethod(methodName);
    }

    @Tool("""
            List all methods of a class
            """)
    public List<CodeMemberInfo> listMethods( String repositoryId, String className ) {

        return listMethodsTool.listMethods(className);
    }

}
