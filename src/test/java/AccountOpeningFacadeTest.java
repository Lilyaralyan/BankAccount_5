import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountOpeningFacadeTest {
    @Test
    void тест_открытия_счета_через_фасад() {
        AccountOpeningFacade facade = new AccountOpeningFacade();
        // Просто проверяем, что метод отрабатывает без ошибок
        assertDoesNotThrow(() -> facade.openAccount("Иван"));
    }
}