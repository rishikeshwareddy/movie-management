package com.moviemangement.catalog.health.controller;

import com.moviemangement.catalog.health.model.ResponseGetInfo;
import com.moviemangement.catalog.health.service.HealthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health") // Group-level base path
@Slf4j
public class Health {
    @Autowired
    private HealthService healthService;



    @RequestMapping(
            value = "/info",
            method = RequestMethod.GET,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseGetInfo getInfo() {
        return healthService.getInfo();
    }
}
