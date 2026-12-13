package edu.project;

public class BrokenTariff implements DeliveryTariff {
    public double cost(Shipment s) {
        if (s == null) throw new IllegalArgumentException("Посылка не может быть null");
        if (s.getWeight() > 10) return -100; // Нарушение правила №1
        return s.getWeight() * 10;
    }
}