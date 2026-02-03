package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VehicleRef {
    @JsonProperty("value")
    private String value;

    public VehicleRef() {}
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}