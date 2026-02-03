package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProducerRef {
    @JsonProperty("value")
    private String value;

    public ProducerRef() {}
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}