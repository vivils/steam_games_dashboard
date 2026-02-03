package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class VehicleActivity {
    @JsonProperty("ValidUntilTime")
    private long validUntilTime;

    @JsonProperty("RecordedAtTime")
    private long recordedAtTime;

    @JsonProperty("MonitoredVehicleJourney")
    private MonitoredVehicleJourney monitoredVehicleJourney;

    public VehicleActivity(){}

    // Getters & Setters
    public long getValidUntilTime() { return validUntilTime; }
    public void setValidUntilTime(long validUntilTime) { this.validUntilTime = validUntilTime; }

    public long getRecordedAtTime() { return recordedAtTime; }
    public void setRecordedAtTime(long recordedAtTime) { this.recordedAtTime = recordedAtTime; }

    public MonitoredVehicleJourney getMonitoredVehicleJourney() { return monitoredVehicleJourney; }
    public void setMonitoredVehicleJourney(MonitoredVehicleJourney monitoredVehicleJourney) { this.monitoredVehicleJourney = monitoredVehicleJourney; }
}