package org.elastic.template;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class TemplateLoader {

    @Getter
    @RequiredArgsConstructor
    public static class TemplateDescriptor {

        private final String name;
        private final String content;
    }

    public List<TemplateDescriptor> loadTemplates(
            String templatesPath
    ) throws IOException {

        List<TemplateDescriptor> result =
                new ArrayList<>();

        Path base = Path.of(templatesPath);

        Files.walk(base)
                .filter(Files::isRegularFile)
                .filter(p -> {

                    String ext =
                            FilenameUtils.getExtension(
                                    p.getFileName().toString()
                            );

                    return ext.equalsIgnoreCase("json");
                })
                .forEach(p -> {

                    try {

                        result.add(
                                new TemplateDescriptor(
                                        base.relativize(p)
                                                .toString()
                                                .replace('\\', '/'),
                                        Files.readString(
                                                p,
                                                StandardCharsets.UTF_8
                                        )
                                )
                        );

                    } catch (Exception e) {

                        log.error(
                                "Failed loading template {}",
                                p
                        );
                    }
                });

        return result;
    }
}