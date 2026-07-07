package com.puneet.copilot.intelligence.parser;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.Node;
import com.puneet.copilot.intelligence.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;



@Component
@Slf4j
public class JavaLanguageParser implements LanguageParser{

    private final JavaParser parser;

    public JavaLanguageParser() {

        ParserConfiguration configuration = new ParserConfiguration();

        configuration.setLanguageLevel(
                ParserConfiguration.LanguageLevel.JAVA_21);

        this.parser = new JavaParser(configuration);
    }
    @Override
    public boolean supports( Path file ) {

        log.info("Checking support for {}", file);
        return file.toString().endsWith(".java");
    }

    @Override
    public ParsedFile parse( Path file ) throws IOException {
        log.info("Parsing Java file {}", file);
        CompilationUnit compilationUnit =
                parser.parse(file)
                        .getResult()
                        .orElseThrow();


        String packageName= compilationUnit.getPackageDeclaration().
                map(pd-> pd.getNameAsString()).orElse("");

        List<String> imports = compilationUnit.getImports().
                stream().map(i-> i.getNameAsString()).toList();


        List<ParsedClass> classes =
                compilationUnit.findAll(ClassOrInterfaceDeclaration.class)
                        .stream()
                        .map(clazz ->
                            extractClassData(clazz, packageName))
                .toList();
        return  new ParsedFile(
                "JAVA",
                file.toString(),
                classes,
                imports,null
        );
    }

    @Override
    public Optional<String> extractClass( Path file, String className ) throws IOException {
        CompilationUnit cu =
                parser.parse(file)
                        .getResult()
                        .orElseThrow();

        return cu.findFirst(
                        ClassOrInterfaceDeclaration.class,
                        c -> c.getNameAsString().equals(className))
                .map(Node::toString);
    }

    @Override
    public Optional<String> extractMethod( Path file, String className, String methodName ) throws IOException {
        CompilationUnit cu =
                parser.parse(file)
                        .getResult()
                        .orElseThrow();

        Optional<ClassOrInterfaceDeclaration> clazz =
                cu.findFirst(
                        ClassOrInterfaceDeclaration.class,
                        c -> c.getNameAsString().equals(className));

        if (clazz.isEmpty()) {
            return Optional.empty();
        }

        return clazz.get()
                .findFirst(
                        MethodDeclaration.class,
                        m -> m.getNameAsString().equals(methodName))
                .map(Node::toString);
    }

    private static ParsedClass  extractClassData( ClassOrInterfaceDeclaration clazz, String packageName ) {
        List<ParsedMethod> methods =
                clazz.getMethods()
                        .stream()
                        .map(method ->
                                new ParsedMethod(
                                        method.getNameAsString(),
                                        method.getTypeAsString(),
                                        method.getParameters()
                                                .stream()
                                                .map(p -> extractMethodParameters(p))
                                                .toList(),
                                        List.of()
                                ))
                        .toList();

     return    new ParsedClass(
                clazz.getNameAsString(),
                packageName,
                clazz.isInterface()
                        ? ClassType.INTERFACE
                        : ClassType.CLASS,
                methods,
                List.of()
        );
    }

    private static ParsedParameter extractMethodParameters( Parameter p ) {
        return  new ParsedParameter(p.getNameAsString(), p.getTypeAsString());
    }
}
