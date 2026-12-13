package edu.project;

public class StandardTariff implements DeliveryTariff {
    public double cost(Shipment s) {
        if (s == null) throw new IllegalArgumentException("Посылка не может быть null");
        return s.getWeight() * 10 + s.getDistance() * 0.5;
    }
}