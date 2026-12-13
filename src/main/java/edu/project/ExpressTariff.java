package edu.project;

public class ExpressTariff implements DeliveryTariff {
    public double cost(Shipment s) {
        if (s == null) throw new IllegalArgumentException("Посылка не может быть null");
        return s.getWeight() * 20 + 100;
    }
}