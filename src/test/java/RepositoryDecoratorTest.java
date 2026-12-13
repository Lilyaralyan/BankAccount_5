import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RepositoryDecoratorTest {

    // Простая реализация-заглушка для теста
    class InMemoryRepo implements TransactionRepository {
        List<Transaction> list = new ArrayList<>();
        public void save(Transaction t) { list.add(t); }
        public List<Transaction> findAll() { return list; }
    }

    @Test
    void тест_цепочки_декораторов() {
        TransactionRepository base = new InMemoryRepo();
        TransactionRepository cached = new CachingTransactionRepository(base);
        TransactionRepository logged = new LoggingTransactionRepository(cached);

        // 1. Сохраняем (должно залогироваться)
        logged.save(new Transaction("1", Transaction.Type.DEPOSIT, new Money(100, "RUB"), LocalDateTime.now()));

        // 2. Читаем (должно закешироваться)
        System.out.println("--- Первое чтение ---");
        logged.findAll();

        // 3. Читаем снова (должно взять из кеша)
        System.out.println("--- Второе чтение ---");
        logged.findAll();
    }
}