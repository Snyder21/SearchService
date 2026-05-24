package org.elastic.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elastic.config.BootstrapConfig;
import org.elastic.http.ElasticRestClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ComponentTemplateService {

    private final ElasticRestClient restClient;

    public void putComponentTemplate(
            BootstrapConfig cfg,
            String name,
            String json
    ) throws Exception {

        restClient.put(
                cfg,
                "/_component_template/" + name,
                json
        );

        log.info(
                "Uploaded component template {}",
                name
        );
    }
}