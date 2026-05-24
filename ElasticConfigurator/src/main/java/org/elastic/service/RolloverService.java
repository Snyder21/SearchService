package org.elastic.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elastic.config.BootstrapConfig;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RolloverService {

    private final IndexCreationService indexCreationService;

    public void bootstrapRolloverIndex(
            BootstrapConfig cfg,
            String aliasName
    ) throws Exception {

        String firstIndex = aliasName + "-000001";

        String body = """
                {
                  "aliases": {
                    "%s": {
                      "is_write_index": true
                    }
                  }
                }
                """.formatted(aliasName);

        indexCreationService.createIndex(
                cfg,
                firstIndex,
                body
        );

        log.info(
                "Created rollover write index {}",
                firstIndex
        );
    }
}