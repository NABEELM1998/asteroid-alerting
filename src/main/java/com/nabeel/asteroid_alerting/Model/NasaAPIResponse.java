package com.nabeel.asteroid_alerting.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class NasaAPIResponse {

    @JsonProperty("element_count")
    private long elementCount;
    @JsonProperty("near_earth_objects")
    private Map<LocalDate, List<Asteroid>> nearEarthObjects;

    public long getElementCount() {
        return elementCount;
    }

    public void setElementCount(long elementCount) {
        this.elementCount = elementCount;
    }

    public Map<LocalDate, List<Asteroid>> getNearEarthObjects() {
        return nearEarthObjects;
    }

    public void setNearEarthObjects(Map<LocalDate, List<Asteroid>> nearEarthObjects) {
        this.nearEarthObjects = nearEarthObjects;
    }

    @Override
    public String toString() {
        return "NasaAPIResponse{" +
                "elementCount=" + elementCount +
                ", nearEarthObjects=" + nearEarthObjects +
                '}';
    }
}
