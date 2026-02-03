package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SiriResponse {
    @JsonProperty("ServiceDelivery")
    private ServiceDelivery serviceDelivery;

    public SiriResponse() {}

    public ServiceDelivery getServiceDelivery() {
        return serviceDelivery;
    }

    public void setServiceDelivery(ServiceDelivery serviceDelivery) {
        this.serviceDelivery = serviceDelivery;
    }
}