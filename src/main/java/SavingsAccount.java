import java.time.LocalDate;

public class SavingsAccount extends Account {
    private final LocalDate unlockDate;

    public SavingsAccount(String number, String owner, Money balance, LocalDate unlockDate,
                          FeePolicy feePolicy, Tariff tariff, ClientStatus status,
                          TimeSource timeSource, RandomSource randomSource, TransactionRepository transactionRepository) {
        super(number, owner, balance, feePolicy, tariff, status, timeSource, randomSource, transactionRepository);
        this.unlockDate = unlockDate;
    }

    @Override
    public Money withdrawLimit() {
        if (LocalDate.now().isBefore(unlockDate)) return new Money(0, getCurrency());
        return balance;
    }
}