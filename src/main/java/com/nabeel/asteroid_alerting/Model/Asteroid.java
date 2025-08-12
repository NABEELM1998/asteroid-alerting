package com.nabeel.asteroid_alerting.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Asteroid {

    @JsonProperty("name")
    private String name;
    @JsonProperty("is_potentially_hazardous_asteroid")
    private boolean isPotentiallyHazardous;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPotentiallyHazardous() {
        return isPotentiallyHazardous;
    }

    public void setPotentiallyHazardous(boolean potentiallyHazardous) {
        isPotentiallyHazardous = potentiallyHazardous;
    }

    @Override
    public String toString() {
        return "Asteroid{" +
                "name='" + name + '\'' +
                ", isPotentiallyHazardous=" + isPotentiallyHazardous +
                '}';
    }
}
