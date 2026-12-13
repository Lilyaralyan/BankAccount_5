import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AuditLogTest {

    @Test
    void тест_проверки_аудита_стал_возможен_после_внедрения() {
        InMemoryAuditLog fakeLog = new InMemoryAuditLog();
        Bank bank = new Bank(fakeLog);

        Account acc = new DebitAccount("123", "Иван", new Money(100, "RUB"),
                new NoFeePolicy(), new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.of(2023, 1, 1, 12, 0),
                () -> "TEST-ID",
                new TransactionRepository() {
                    public void save(Transaction t) {}
                    public List<Transaction> findAll() { return new ArrayList<>(); }
                }
        );

        bank.openAccount(acc);

        assertEquals(1, fakeLog.getLogs().size());
        assertTrue(fakeLog.getLogs().get(0).contains("Открыт счет: 123"));
    }
}