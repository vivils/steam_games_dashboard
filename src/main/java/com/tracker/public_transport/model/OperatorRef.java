package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OperatorRef {
    @JsonProperty("value")
    private String value;

    public OperatorRef(){}
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}