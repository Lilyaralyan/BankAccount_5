import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentOrderBuilderTest {

    @Test
    void сборка_корректного_платежного_поручения() {
        PaymentOrder order = new PaymentOrderBuilder()
                .payer("Иванов")
                .recipient("Петров")
                .amount(new Money(1000, "RUB"))
                .purpose("Оплата услуг")
                .urgent(true)
                .commission(50.0)
                .build();

        assertNotNull(order);
        assertEquals("Иванов", order.getPayer());
        assertTrue(order.isUrgent());
    }

    @Test
    void отклонение_при_отсутствии_плательщика() {
        assertThrows(IllegalArgumentException.class, () -> new PaymentOrderBuilder()
                .recipient("Петров")
                .amount(new Money(1000, "RUB"))
                .purpose("Оплата")
                .build());
    }

    @Test
    void отклонение_при_нулевой_сумме() {
        assertThrows(IllegalArgumentException.class, () -> new PaymentOrderBuilder()
                .payer("Иванов")
                .recipient("Петров")
                .amount(new Money(0, "RUB"))
                .purpose("Оплата")
                .build());
    }
}