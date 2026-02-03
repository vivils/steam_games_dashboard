package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MonitoredVehicleJourney {
    @JsonProperty("LineRef")
    private LineRef lineRef;

    @JsonProperty("DirectionRef")
    private DirectionRef directionRef;

    @JsonProperty("FramedVehicleJourneyRef")
    private FramedVehicleJourneyRef framedVehicleJourneyRef;

    @JsonProperty("OperatorRef")
    private OperatorRef operatorRef;

    @JsonProperty("OriginName")
    private NamedPlace originName;

    @JsonProperty("DestinationName")
    private NamedPlace destinationName;

    @JsonProperty("Monitored")
    private boolean monitored;

    @JsonProperty("VehicleLocation")
    private VehicleLocation vehicleLocation;

    @JsonProperty("Bearing")
    private int bearing;

    @JsonProperty("Delay")
    private String delay;

    @JsonProperty("VehicleRef")
    private VehicleRef vehicleRef;

    public MonitoredVehicleJourney(){}

    public LineRef getLineRef() { return lineRef; }
    public void setLineRef(LineRef lineRef) { this.lineRef = lineRef; }

    public DirectionRef getDirectionRef() { return directionRef; }
    public void setDirectionRef(DirectionRef DirectionRef) { this.directionRef = DirectionRef; }

    public FramedVehicleJourneyRef getFramedVehicleJourneyRef() { return framedVehicleJourneyRef; }
    public void setFramedVehicleJourneyRef(FramedVehicleJourneyRef FramedVehicleJourneyRef) { this.framedVehicleJourneyRef = FramedVehicleJourneyRef; }

    public OperatorRef getOperatorRef() { return operatorRef; }
    public void setOperatorRef(OperatorRef OperatorRef) { this.operatorRef = OperatorRef; }

    public NamedPlace getOriginName() { return originName; }
    public void setOriginName(NamedPlace originName) { this.originName = originName; }

    public NamedPlace getDestinationName() { return destinationName; }
    public void setDestinationName(NamedPlace destinationName) { this.destinationName = destinationName; }

    public boolean getMonitored() { return monitored; }
    public void setMonitored(boolean monitored) { this.monitored = monitored; }

    public VehicleLocation getVehicleLocation() { return vehicleLocation; }
    public void setVehicleLocation(VehicleLocation vehicleLocation) { this.vehicleLocation = vehicleLocation; }

    public int getBearing() { return bearing; }
    public void setBearing(int bearing) { this.bearing = bearing; }

    public String getDelay() { return delay; }
    public void setDelay(String delay) { this.delay = delay; }

    public VehicleRef getVehicleRef() { return vehicleRef; }
    public void setVehicleRef(VehicleRef vehicleRef) { this.vehicleRef = vehicleRef; }
}