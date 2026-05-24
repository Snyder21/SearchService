package org.elastic.bootstrap;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elastic.config.BootstrapConfig;
import org.elastic.service.ComponentTemplateService;
import org.elastic.service.ILMService;
import org.elastic.service.IndexTemplateService;
import org.elastic.service.RolloverService;
import org.elastic.template.TemplateLoader;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class BootstrapOrchestrator {

    private final TemplateLoader templateLoader;

    private final ComponentTemplateService componentService;
    private final ILMService ilmService;
    private final IndexTemplateService indexService;
    private final RolloverService rolloverService;

    public void run(BootstrapConfig config)
            throws Exception {

        log.info("=================================");
        log.info("BOOTSTRAP PROCESS STARTED");
        log.info("=================================");

        log.info(
                "Loading templates from {}",
                config.getTemplatesPath()
        );

        var templates =
                templateLoader.loadTemplates(
                        config.getTemplatesPath()
                );

        log.info(
                "Total templates found: {}",
                templates.size()
        );

        for (var template : templates) {

            String path = template.getName();

            String content =
                    template.getContent();

            String name =
                    config.getIndexName();

            log.info("---------------------------------");
            log.info("Processing template: {}", path);

            if (path.startsWith("component/")) {

                log.info(
                        "Component template creation started: {}",
                        name
                );

                componentService.putComponentTemplate(
                        config,
                        name,
                        content
                );

                log.info(
                        "Component template created successfully: {}",
                        name
                );
            }

            else if (path.startsWith("ilm/")) {

                log.info(
                        "ILM policy creation started: {}",
                        name
                );

                ilmService.putPolicy(
                        config,
                        name,
                        content
                );

                log.info(
                        "ILM policy created successfully: {}",
                        name
                );
            }

            else if (path.startsWith("index/")) {

                log.info(
                        "Index creation started: {}",
                        name
                );

                indexService.putIndexTemplate(
                        config,
                        name,
                        content
                );

                log.info(
                        "Index template created successfully: {}",
                        name
                );

                if ("Y".equalsIgnoreCase(
                        config.getRolloverEnabled())) {

                    log.info(
                            "Rollover enabled for index: {}",
                            name
                    );

                    log.info(
                            "Bootstrap write index creation started"
                    );

                    rolloverService.bootstrapRolloverIndex(
                            config,
                            name
                    );

                    log.info(
                            "Bootstrap write index created successfully"
                    );
                }
            }

            else {

                log.warn(
                        "Unknown template type: {}",
                        path
                );
            }

            log.info("---------------------------------");
        }

        log.info("=================================");
        log.info("BOOTSTRAP PROCESS COMPLETED");
        log.info("=================================");
    }

    private String extractName(String path) {

        String file =
                path.substring(
                        path.lastIndexOf('/') + 1
                );

        return file.replace(".json", "");
    }
}