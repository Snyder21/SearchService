package org.elastic.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elastic.config.BootstrapConfig;
import org.elastic.http.ElasticRestClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class IndexCreationService {

    private final ElasticRestClient restClient;

    public void createIndex(
            BootstrapConfig cfg,
            String indexName,
            String json
    ) throws Exception {

        restClient.put(
                cfg,
                "/" + indexName,
                json
        );

        log.info("Created index {}", indexName);
    }
}
