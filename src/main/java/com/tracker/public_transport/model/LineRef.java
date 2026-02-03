package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineRef {
    @JsonProperty("value")
    private String value;

    public LineRef(){}
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}