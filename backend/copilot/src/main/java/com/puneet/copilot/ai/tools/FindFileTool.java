package com.puneet.copilot.ai.tools;

import com.puneet.copilot.ai.context.ConversationContextHolder;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

@Component
@Slf4j
public class FindFileTool {



    @Tool("""
            Find files by filename.

            Always use this tool whenever the user asks:
            - where is a file
            - locate a file
            - find a file
            - show the path of a file

            Do not answer from memory.
            """)
    public List<String> findFile(  String name ) {
        log.info("Find file tool is called");
        String repositoryId =
                ConversationContextHolder
                        .get()
                        .repositoryId();

        Path repository = Paths.get("uploads", repositoryId);


        try (Stream<Path> stream = Files.walk(repository)) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(path ->
                            path.getFileName()
                                    .toString()
                                    .toLowerCase()
                                    .contains(name.toLowerCase()))
                    .map(repository::relativize)
                    .map(Path::toString)
                    .toList();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
