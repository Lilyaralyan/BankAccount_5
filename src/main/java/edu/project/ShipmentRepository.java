package edu.project;
import java.util.List;

public interface ShipmentRepository {
    void save(Shipment shipment, double price);
    List<Double> allPrices();
}