import java.util.List;

public class LoggingTransactionRepository implements TransactionRepository {
    private final TransactionRepository inner;

    public LoggingTransactionRepository(TransactionRepository inner) {
        this.inner = inner;
    }

    @Override
    public void save(Transaction transaction) {
        System.out.println("[LOG] Сохранение транзакции: " + transaction.getId());
        inner.save(transaction);
    }

    @Override
    public List<Transaction> findAll() {
        System.out.println("[LOG] Чтение всех транзакций");
        return inner.findAll();
    }
}