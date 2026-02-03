package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SiriWrapper {
    @JsonProperty("Siri")
    private SiriResponse siriResponse; // This contains ServiceDelivery

    public SiriWrapper() {}

    public SiriResponse getSiriResponse() { return siriResponse; }
    public void setSiriResponse(SiriResponse siriResponse) { this.siriResponse = siriResponse; }
}