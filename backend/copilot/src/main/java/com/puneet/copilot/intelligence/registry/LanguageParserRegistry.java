package com.puneet.copilot.intelligence.registry;


import com.puneet.copilot.intelligence.parser.LanguageParser;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Component
public class LanguageParserRegistry {


    private final List<LanguageParser> parsers;

    public LanguageParserRegistry( List<LanguageParser> parsers ) {
        this.parsers = parsers;
    }

    public Optional<LanguageParser> resolve( Path file ){

        return parsers.stream().filter(parsers-> parsers.supports(file)).findFirst();

    }
}
