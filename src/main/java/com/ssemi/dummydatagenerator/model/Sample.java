package com.ssemi.dummydatagenerator.model;

public class Sample {
    private String sampleId;
    private String name;
    private double avgProductionTime;
    private double yield;
    private int stockQuantity;

    public Sample(String sampleId, String name, double avgProductionTime, double yield, int stockQuantity) {
        this.sampleId = sampleId;
        this.name = name;
        this.avgProductionTime = avgProductionTime;
        this.yield = yield;
        this.stockQuantity = stockQuantity;
    }

    public String getSampleId() { return sampleId; }
    public String getName() { return name; }
}
