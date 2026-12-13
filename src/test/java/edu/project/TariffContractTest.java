package edu.project;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public abstract class TariffContractTest {
    protected abstract DeliveryTariff tariff();

    @ParameterizedTest
    @ValueSource(doubles = {0.5, 5, 10, 14.9, 23, 40})
    void стоимость_не_отрицательна(double weight) {
        assertTrue(tariff().cost(new Shipment(weight, 100, false)) >= 0);
    }

    @Test
    void при_увеличении_веса_стоимость_не_уменьшается() {
        double light = tariff().cost(new Shipment(5, 100, false));
        double heavy = tariff().cost(new Shipment(20, 100, false));
        assertTrue(heavy >= light);
    }

    @Test
    void повторный_вызов_дает_тот_же_результат() {
        Shipment s = new Shipment(10, 100, false);
        assertEquals(tariff().cost(s), tariff().cost(s));
    }

    @Test
    void вызов_с_null_отклоняется() {
        assertThrows(IllegalArgumentException.class, () -> tariff().cost(null));
    }
}

// Классы-наследники для проверки всех реализаций
class StandardTariffTest extends TariffContractTest {
    protected DeliveryTariff tariff() { return new StandardTariff(); }
}
class ExpressTariffTest extends TariffContractTest {
    protected DeliveryTariff tariff() { return new ExpressTariff(); }
}
class
FragileTariffTest extends TariffContractTest {
    protected DeliveryTariff tariff() { return new FragileTariff(); }
}
class BrokenTariffTest extends TariffContractTest {
    protected DeliveryTariff tariff() { return new BrokenTariff(); }
}