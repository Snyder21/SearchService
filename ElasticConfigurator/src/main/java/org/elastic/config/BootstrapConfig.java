package org.elastic.config;

import lombok.Data;

@Data
public class BootstrapConfig {

    private String host;
    private String port;
    private String protocolMode;
    private String clusterName;
    private String indexName;

    private String username;
    private String password;

    private String templatesPath;

    private int connectTimeoutMs;
    private int socketTimeoutMs;

    private boolean dryRun;

    private String rolloverEnabled;
}