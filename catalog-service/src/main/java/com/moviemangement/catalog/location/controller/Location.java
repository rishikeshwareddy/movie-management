package com.moviemangement.catalog.location.controller;


import com.moviemangement.catalog.location.model.AddLocationRequest;
import com.moviemangement.catalog.location.model.AddLocationResponse;
import com.moviemangement.catalog.location.model.GetLocationsResponse;
import com.moviemangement.catalog.location.service.LocationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/location")
@Slf4j
public class Location {

    @Autowired
    private LocationService locationService;

    @RequestMapping(
            value = "/addLocation",
            method = RequestMethod.POST,
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<AddLocationResponse> addNewLocation(@RequestBody AddLocationRequest request) {
        log.info("Add location request: location name: {}, state: {}", request.getLocationName(), request.getState());
        try {
            AddLocationResponse response = new AddLocationResponse();
            if (request.getLocationName().isEmpty()) {
                log.error("Location name is emissing");
                response.setStatus("error");
                response.setErrors(List.of("Location name is missing"));
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            if (request.getState().isEmpty()) {
                log.error("State is emissing");
                response.setStatus("error");
                response.setErrors(List.of("State is missing"));
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            response = locationService.addNewLocation(request);
            if (response.getStatus().equals("error")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            String errMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            log.error("Failed to add location, error: {}", errMsg);
            AddLocationResponse errorResponse = new AddLocationResponse();
            errorResponse.setStatus("error");
            errorResponse.setErrors(List.of(errMsg));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @RequestMapping(
            value = "/getLocations",
            method = RequestMethod.GET,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<GetLocationsResponse> getLocations() {
        log.info("Get all locations called");
        try {
            GetLocationsResponse response = locationService.getAllLocations();
            if (response.getStatus().equals("error")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            String errMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            log.error("Failed to get locations, error: {}", errMsg);
            GetLocationsResponse errorResponse = new GetLocationsResponse();
            errorResponse.setStatus("error");
            errorResponse.setErrors(List.of(errMsg));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
