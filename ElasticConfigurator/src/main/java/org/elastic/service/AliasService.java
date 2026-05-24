package org.elastic.service;

import lombok.RequiredArgsConstructor;
import org.elastic.config.BootstrapConfig;
import org.elastic.http.ElasticRestClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AliasService {

    private final ElasticRestClient restClient;

    public void applyAlias(
            BootstrapConfig cfg,
            String json
    ) throws Exception {

        restClient.post(
                cfg,
                "/_aliases",
                json
        );
    }
}