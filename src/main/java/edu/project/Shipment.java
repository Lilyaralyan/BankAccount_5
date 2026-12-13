package edu.project;

public class Shipment {
    private final double weight;
    private final double distance;
    private final boolean fragile;

    public Shipment(double weight, double distance, boolean fragile) {
        this.weight = weight;
        this.distance = distance;
        this.fragile = fragile;
    }
    public double getWeight() { return weight; }
    public double getDistance() { return distance; }
    public boolean isFragile() { return fragile; }
}