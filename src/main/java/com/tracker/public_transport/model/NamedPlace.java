package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class NamedPlace {
    @JsonProperty("value")
    private String value;

    @JsonProperty("lang")
    private String lang;

    public NamedPlace(){}

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public String getLang() { return lang; }
    public void setLang(String lang) { this.lang = lang; }
}