package com.moviemangement.catalog.location.service;

import com.moviemangement.catalog.location.controller.Location;
import com.moviemangement.catalog.location.entity.LocationEntity;
import com.moviemangement.catalog.location.model.AddLocationRequest;
import com.moviemangement.catalog.location.model.AddLocationResponse;
import com.moviemangement.catalog.location.model.GetLocationsResponse;
import com.moviemangement.catalog.location.model.Locations;
import com.moviemangement.catalog.location.repository.LocationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;
    public AddLocationResponse addNewLocation(AddLocationRequest request) {
        log.info("tracking location service");
        try {
            locationRepository.findByLocationIgnoreCase(request.getLocationName())
            .ifPresent(existing -> {
                throw new IllegalArgumentException("Location already exists");
            });
            LocationEntity location = LocationEntity.builder()
                    .location(request.getLocationName())
                    .state(request.getState())
                    .isActive(true)
                    .build();
            LocationEntity responseLocation = locationRepository.save(location);
            AddLocationResponse response = new AddLocationResponse();
            response.setStatus("success");
            response.setData(responseLocation);
            return response;
        } catch (Exception e) {
            String errMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            log.error("Failed to add location, error: {}", errMsg);
            AddLocationResponse errorResponse = new AddLocationResponse();
            errorResponse.setStatus("error");
            errorResponse.setErrors(List.of(errMsg));
            return errorResponse;
        }
    }

    public GetLocationsResponse getAllLocations() {
        try {
            GetLocationsResponse response = new GetLocationsResponse();
            List<LocationEntity> locations = locationRepository.findAll();
            Locations allLocations = Locations.builder().locations(locations).build();
            response.setStatus("success");
            response.setData(allLocations);
            return response;
        } catch (Exception e) {
            String errMsg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
            log.error("Failed to get All Locations, error : {}", errMsg);
            GetLocationsResponse errorResponse = new GetLocationsResponse();
            errorResponse.setStatus("error");
            errorResponse.setErrors(List.of(errMsg));
            return errorResponse;
        }
    }
}
