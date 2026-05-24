package org.elastic.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.configuration.ConfigurationException;
import org.apache.commons.configuration.HierarchicalINIConfiguration;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
@Slf4j
public class ConfigLoader {

    public BootstrapConfig load(String configPath) {

        BootstrapConfig cfg = new BootstrapConfig();

        try {

            File file = new File(configPath);

            if (!file.exists()) {
                throw new RuntimeException(
                        "Config file not found: " + configPath
                );
            }

            HierarchicalINIConfiguration config =
                    new HierarchicalINIConfiguration(file);

            cfg.setHost(
                    config.getString("elasticsearch.host")
            );

            cfg.setPort(
                    config.getString("elasticsearch.port")
            );

            cfg.setProtocolMode(
                    config.getString("elasticsearch.protocolMode")
            );

            cfg.setClusterName(
                    config.getString("elasticsearch.clusterName")
            );

            cfg.setIndexName(
                    config.getString("elasticsearch.indexName")
            );

            cfg.setUsername(
                    config.getString("elasticsearch.username")
            );

            cfg.setPassword(
                    config.getString("elasticsearch.password")
            );

            cfg.setTemplatesPath(
                    config.getString(
                            "bootstrap.templatesPath",
                            "templates"
                    )
            );

            cfg.setDryRun(
                    config.getBoolean(
                            "bootstrap.dryRun",
                            false
                    )
            );

            cfg.setRolloverEnabled(
                    config.getString(
                            "bootstrap.rolloverEnabled",
                            "N"
                    )
            );

            log.info(
                    "Loaded configuration from {}",
                    configPath
            );

            return cfg;

        } catch (ConfigurationException e) {

            throw new RuntimeException(e);
        }
    }
}