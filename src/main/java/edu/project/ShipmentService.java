package edu.project;

public class ShipmentService {
    private final DeliveryTimeSource time;
    private final DeliveryRandomSource random;
    private final ShipmentRepository repository;

    public ShipmentService(DeliveryTimeSource time, DeliveryRandomSource random, ShipmentRepository repository) {
        this.time = time;
        this.random = random;
        this.repository = repository;
    }

    public double register(Shipment shipment, DeliveryTariff tariff) {
        double price = tariff.cost(shipment);

        // Ночная надбавка (после 22:00)
        if (time.hourOfDay() >= 22) {
            price *= 1.15;
        }

        // Лотерейная скидка (10%)
        if (random.isLucky()) {
            price *= 0.9;
        }

        repository.save(shipment, price);
        return price;
    }
}