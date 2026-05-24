package org.elastic.http;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elastic.config.BootstrapConfig;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;

@Component
@RequiredArgsConstructor
@Slf4j
public class ElasticRestClient {

    private final HttpClient client =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(30))
                    .build();

    public String put(
            BootstrapConfig cfg,
            String endpoint,
            String body
    ) throws Exception {

        String url = buildUrl(cfg, endpoint);

        HttpRequest.Builder builder =
                HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .PUT(
                                HttpRequest.BodyPublishers.ofString(
                                        body,
                                        StandardCharsets.UTF_8
                                )
                        );

        addAuth(cfg, builder);

        HttpResponse<String> response =
                client.send(
                        builder.build(),
                        HttpResponse.BodyHandlers.ofString()
                );

        log.info("PUT {} -> {}", endpoint, response.statusCode());

        return response.body();
    }

    public String post(
            BootstrapConfig cfg,
            String endpoint,
            String body
    ) throws Exception {

        String url = buildUrl(cfg, endpoint);

        HttpRequest.Builder builder =
                HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .POST(
                                HttpRequest.BodyPublishers.ofString(
                                        body,
                                        StandardCharsets.UTF_8
                                )
                        );

        addAuth(cfg, builder);

        HttpResponse<String> response =
                client.send(
                        builder.build(),
                        HttpResponse.BodyHandlers.ofString()
                );

        log.info("POST {} -> {}", endpoint, response.statusCode());

        return response.body();
    }

    public String get(
            BootstrapConfig cfg,
            String endpoint
    ) throws Exception {

        String url = buildUrl(cfg, endpoint);

        HttpRequest.Builder builder =
                HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET();

        addAuth(cfg, builder);

        HttpResponse<String> response =
                client.send(
                        builder.build(),
                        HttpResponse.BodyHandlers.ofString()
                );

        return response.body();
    }

    private String buildUrl(
            BootstrapConfig cfg,
            String endpoint
    ) {

        return cfg.getProtocolMode() +
                "://" +
                cfg.getHost() +
                ":" +
                cfg.getPort() +
                endpoint;
    }

    private void addAuth(
            BootstrapConfig cfg,
            HttpRequest.Builder builder
    ) {

        if (cfg.getUsername() == null ||
                cfg.getUsername().isBlank()) {
            return;
        }

        String auth =
                cfg.getUsername() +
                        ":" +
                        cfg.getPassword();

        String encoded =
                Base64.getEncoder()
                        .encodeToString(auth.getBytes());

        builder.header(
                "Authorization",
                "Basic " + encoded
        );
    }
}