package org.elastic;

import lombok.extern.slf4j.Slf4j;
import org.elastic.bootstrap.BootstrapOrchestrator;
import org.elastic.config.BootstrapConfig;
import org.elastic.config.ConfigLoader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.io.File;
import java.nio.file.Paths;

@SpringBootApplication
@Slf4j
public class Main {

    public static void main(String[] args) {

        String appHome = System.getProperty("app.home");

        if (appHome == null || appHome.isEmpty()) {

            appHome = System.getProperty("user.dir");

            System.setProperty("app.home", appHome);
        }

        File logsDir =
                Paths.get(appHome, "logs").toFile();

        if (!logsDir.exists()) {

            logsDir.mkdirs();
        }

        log.info(
                "Starting application, app.home={}",
                appHome
        );

        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner run(
            BootstrapOrchestrator orchestrator,
            ConfigLoader configLoader
    ) {

        return args -> {

            log.info(
                    "Running bootstrap configuration..."
            );

            try {

                String configPath =
                        "config/config.ini";

                if (args.length > 0) {

                    configPath = args[0];
                }

                BootstrapConfig config =
                        configLoader.load(configPath);

                orchestrator.run(config);

            } catch (Exception e) {

                log.error(
                        "Bootstrap failed: {}",
                        e.getMessage(),
                        e
                );
            }
        };
    }
}