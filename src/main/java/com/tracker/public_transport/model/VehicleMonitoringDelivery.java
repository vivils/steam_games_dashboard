package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class VehicleMonitoringDelivery {
    @JsonProperty("VehicleActivity")
    private List<VehicleActivity> vehicleActivity;
    //private String version;
    //private long responseTimestamp;
    //private boolean status;

    public VehicleMonitoringDelivery() {}

    public List<VehicleActivity> getVehicleActivity() { return vehicleActivity; }
    public void setVehicleActivity(List<VehicleActivity> vehicleActivity) { this.vehicleActivity = vehicleActivity; }

    //public String getVersion() { return version; }
    //public void setVersion(String version) { this.version = version; }
//
    //public long getResponseTimestamp() { return responseTimestamp; }
    //public void setResponseTimestamp(long responseTimestamp) { this.responseTimestamp = responseTimestamp; }
//
    //public boolean isStatus() { return status; }
    //public void setStatus(boolean status) { this.status = status; }
}