package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DataFrameRef {

    @JsonProperty("value")
    private String value;

    public DataFrameRef(){}
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}