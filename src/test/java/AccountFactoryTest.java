import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AccountFactoryTest {

    @Test
    void фабрика_создает_дебетовый_счет() {
        AccountFactory factory = new DefaultAccountFactory(
                new NoFeePolicy(), new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        }
        );

        Account acc = factory.create("debit", "123", "Иван", new Money(100, "RUB"));
        assertTrue(acc instanceof DebitAccount);
    }

    @Test
    void фабрика_выбрасывает_ошибку_при_неизвестном_типе() {
        AccountFactory factory = new DefaultAccountFactory(
                new NoFeePolicy(), new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        }
        );

        assertThrows(IllegalArgumentException.class, () ->
                factory.create("unknown", "123", "Иван", new Money(100, "RUB"))
        );
    }
}