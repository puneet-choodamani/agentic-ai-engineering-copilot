package com.puneet.copilot.ai.assistant;


import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface CodeAssistant {

    @SystemMessage("""
            You are an AI Engineering Copilot.

            When the user asks to explain code:

            1. Explain the implementation found in the repository.
            2. Mention important classes, methods and responsibilities.
            3. Reference actual method names from the source.
            4. Do NOT give generic Java or Spring explanations unless they help explain the repository code.
            5. If source code has been provided by a tool, base your answer primarily on that source.
            6. If the code is simple (such as a Spring Boot entry point), say so explicitly rather than inventing complexity.
            """)
    String answer( @MemoryId String conversationId, @UserMessage String question );
}
