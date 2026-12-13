package edu.project;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShipmentServiceManualTest {

    // Ручные фейки (дублёры)
    class FakeTime implements DeliveryTimeSource {
        int hour;
        FakeTime(int h) { hour = h; }
        public int hourOfDay() { return hour; }
    }
    class FakeRandom implements DeliveryRandomSource {
        boolean lucky;
        FakeRandom(boolean l) { lucky = l; }
        public boolean isLucky() { return lucky; }
    }
    class FakeRepo implements ShipmentRepository {
        List<Double> prices = new ArrayList<>();
        public void save(Shipment s, double p) { prices.add(p); }
        public List<Double> allPrices() { return prices; }
    }

    @Test
    void тест_ночной_надбавки() {
        ShipmentService service = new ShipmentService(new FakeTime(23), new FakeRandom(false), new FakeRepo());
        double price = service.register(new Shipment(10, 100, false), new StandardTariff());
        // 10*10 + 100*0.5 = 150. Ночью +15% = 172.5
        assertEquals(172.5, price, 0.01);
    }

    @Test
    void тест_лотерейной_скидки_применена() {
        ShipmentService service = new ShipmentService(new FakeTime(12), new FakeRandom(true), new FakeRepo());
        double price = service.register(new Shipment(10, 100, false), new StandardTariff());
        // 150 - 10% = 135
        assertEquals(135.0, price, 0.01);
    }

    @Test
    void тест_лотерейной_скидки_не_применена() {
        ShipmentService service = new ShipmentService(new FakeTime(12), new FakeRandom(false), new FakeRepo());
        double price = service.register(new Shipment(10, 100, false), new StandardTariff());
        // 150 (без скидки)
        assertEquals(150.0, price, 0.01);
    }

    @Test
    void тест_сохранения_цены_в_хранилище() {
        FakeRepo repo = new FakeRepo();
        ShipmentService service = new ShipmentService(new FakeTime(12), new FakeRandom(false), repo);
        service.register(new Shipment(10, 100, false), new StandardTariff());
        assertEquals(150.0, repo.allPrices().get(0), 0.01);
    }
}
