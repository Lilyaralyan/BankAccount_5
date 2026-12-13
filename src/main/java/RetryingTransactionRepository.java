import java.util.List;

public class RetryingTransactionRepository implements TransactionRepository {
    private final TransactionRepository inner;
    private final int maxRetries;

    public RetryingTransactionRepository(TransactionRepository inner, int maxRetries) {
        this.inner = inner;
        this.maxRetries = maxRetries;
    }

    @Override
    public void save(Transaction transaction) {
        for (int i = 0; i < maxRetries; i++) {
            try {
                inner.save(transaction);
                return;
            } catch (Exception e) {
                System.out.println("[RETRY] Сбой. Попытка " + (i + 1) + " из " + maxRetries);
            }
        }
        throw new RuntimeException("Не удалось сохранить после " + maxRetries + " попыток");
    }

    @Override
    public List<Transaction> findAll() {
        return inner.findAll();
    }
}