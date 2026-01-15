package com.moviemangement.catalog.health.service;

import com.moviemangement.catalog.health.model.ResponseGetInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class HealthService {

    public ResponseGetInfo getInfo() {
        return ResponseGetInfo.builder()
                .message("up")
                .build();
    }
}
