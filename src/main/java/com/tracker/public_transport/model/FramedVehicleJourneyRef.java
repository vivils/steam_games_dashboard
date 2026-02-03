package com.tracker.public_transport.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FramedVehicleJourneyRef {
    @JsonProperty("DataFrameRef")
    private DataFrameRef dataFrameRef;

    @JsonProperty("DatedVehicleJourneyRef")
    private String datedVehicleJourneyRef;

    public FramedVehicleJourneyRef(){}

    public DataFrameRef getDataFrameRef() { return dataFrameRef; }
    public void setDataFrameRef(DataFrameRef dataFrameRef) { this.dataFrameRef = dataFrameRef; }

    public String getDatedVehicleJourneyRef() { return datedVehicleJourneyRef; }
    public void setDatedVehicleJourneyRef(String datedVehicleJourneyRef) { this.datedVehicleJourneyRef = datedVehicleJourneyRef; }
}