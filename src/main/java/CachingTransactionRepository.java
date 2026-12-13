import java.util.List;

public class CachingTransactionRepository implements TransactionRepository {
    private final TransactionRepository inner;
    private List<Transaction> cache = null;

    public CachingTransactionRepository(TransactionRepository inner) {
        this.inner = inner;
    }

    @Override
    public void save(Transaction transaction) {
        cache = null; // Сбрасываем кеш при добавлении
        inner.save(transaction);
    }

    @Override
    public List<Transaction> findAll() {
        if (cache == null) {
            System.out.println("[CACHE] Загрузка из основного хранилища...");
            cache = inner.findAll();
        } else {
            System.out.println("[CACHE] Возврат из кеша");
        }
        return cache;
    }
}