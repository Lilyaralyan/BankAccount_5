import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentAdapterTest {
    @Test
    void успешный_платеж_через_адаптер() {
        PaymentGateway gateway = new ExternalGatewayAdapter(new ExternalGateway());
        assertDoesNotThrow(() -> gateway.pay(new Payment(100.0, "RUB")));
    }

    @Test
    void ошибка_шлюза_бросает_исключение() {
        PaymentGateway gateway = new ExternalGatewayAdapter(new ExternalGateway());
        assertThrows(IllegalStateException.class, () -> gateway.pay(new Payment(0.0, "RUB")));
    }
}