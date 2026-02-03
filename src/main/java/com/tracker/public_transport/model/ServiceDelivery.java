package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ServiceDelivery {
    @JsonProperty("ResponseTimestamp")
    private long responseTimestamp;

    @JsonProperty("ProducerRef")
    private ProducerRef producerRef;

    @JsonProperty("Status")
    private boolean status;

    @JsonProperty("MoreData")
    private boolean moreData;

    @JsonProperty("VehicleMonitoringDelivery")
    private List<VehicleMonitoringDelivery> vehicleMonitoringDelivery;

    public ServiceDelivery(){}

    // Getters & Setters
    public long getResponseTimestamp() { return responseTimestamp; }
    public void setResponseTimestamp(long responseTimestamp) { this.responseTimestamp = responseTimestamp; }

    public ProducerRef getProducerRef() { return producerRef; }
    public void setProducerRef(ProducerRef producerRef) { this.producerRef = producerRef; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    public boolean isMoreData() { return moreData; }
    public void setMoreData(boolean moreData) { this.moreData = moreData; }

    public List<VehicleMonitoringDelivery> getVehicleMonitoringDelivery() { return vehicleMonitoringDelivery; }
    public void setVehicleMonitoringDelivery(List<VehicleMonitoringDelivery> vehicleMonitoringDelivery) { this.vehicleMonitoringDelivery = vehicleMonitoringDelivery; }
}