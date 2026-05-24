package org.elastic.service;

import lombok.RequiredArgsConstructor;
import org.elastic.config.BootstrapConfig;
import org.elastic.http.ElasticRestClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SettingsService {

    private final ElasticRestClient restClient;

    public void putSettings(
            BootstrapConfig cfg,
            String index,
            String settingsJson
    ) throws Exception {

        restClient.put(
                cfg,
                "/" + index + "/_settings",
                settingsJson
        );
    }
}
