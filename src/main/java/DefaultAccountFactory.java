import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class DefaultAccountFactory implements AccountFactory {

    private final Map<String, AccountCreator> registry = new HashMap<>();

    // Внутренний интерфейс для лямбд
    @FunctionalInterface
    public interface AccountCreator {
        Account create(String number, String owner, Money balance);
    }

    public DefaultAccountFactory(FeePolicy feePolicy, Tariff tariff, ClientStatus status,
                                 TimeSource timeSource, RandomSource randomSource, TransactionRepository repository) {

        registry.put("debit", (num, own, bal) ->
                new DebitAccount(num, own, bal, feePolicy, tariff, status, timeSource, randomSource, repository));

        registry.put("credit", (num, own, bal) ->
                new CreditAccount(num, own, bal, new Money(2000, "RUB"), feePolicy, tariff, status, timeSource, randomSource, repository));

        registry.put("savings", (num, own, bal) ->
                new SavingsAccount(num, own, bal, java.time.LocalDate.now().plusDays(30), feePolicy, tariff, status, timeSource, randomSource, repository));
    }

    @Override
    public Account create(String type, String number, String owner, Money balance) {
        AccountCreator creator = registry.get(type.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Неизвестный тип счета: " + type);
        }
        return creator.create(number, owner, balance);
    }
}