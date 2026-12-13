package edu.project;

public class FragileTariff implements DeliveryTariff {
    public double cost(Shipment s) {
        if (s == null) throw new IllegalArgumentException("Посылка не может быть null");
        return s.getWeight() * 15 + (s.isFragile() ? 200 : 0);
    }
}