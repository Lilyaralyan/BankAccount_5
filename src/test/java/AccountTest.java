import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    private Account account;

    @BeforeEach
    void setUp() {
        account = new DebitAccount("123", "Иванов", new Money(1000, "RUB"),
                new NoFeePolicy(), new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.of(2023, 1, 1, 12, 0), // Фейковое время
                () -> "TEST-ID",                            // Фейковый ID
                new TransactionRepository() {               // Фейковое хранилище
                    public void save(Transaction t) {}
                    public List<Transaction> findAll() { return new ArrayList<>(); }
                }
        );
    }

    @Test
    void снятие_суммы_больше_остатка_запрещено() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(1500));
    }

    @Test
    void снятие_всей_суммы_разрешено() { // Проверка границы
        assertDoesNotThrow(() -> account.withdraw(1000));
        assertEquals(0, account.getBalance().getAmount());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -100.5})
    void пополнение_на_неположительную_сумму_запрещено(double sum) {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(sum));
    }

    @Test
    void операция_по_заблокированному_счету_запрещена() {
        account.block();
        assertThrows(IllegalStateException.class, () -> account.withdraw(100));
    }
}