package com.puneet.copilot.intelligence.parser;

import com.puneet.copilot.intelligence.model.ParsedFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public interface LanguageParser {

    boolean supports( Path file );

    ParsedFile parse(Path file) throws IOException;

    Optional<String> extractClass(
            Path file,
            String className) throws IOException;

    Optional<String> extractMethod(
            Path file,
            String className,
            String methodName) throws IOException;
}
