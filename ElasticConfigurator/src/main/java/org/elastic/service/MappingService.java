package org.elastic.service;

import lombok.RequiredArgsConstructor;
import org.elastic.config.BootstrapConfig;
import org.elastic.http.ElasticRestClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MappingService {

    private final ElasticRestClient restClient;

    public void putMapping(
            BootstrapConfig cfg,
            String index,
            String mappingJson
    ) throws Exception {

        restClient.put(
                cfg,
                "/" + index + "/_mapping",
                mappingJson
        );
    }
}
