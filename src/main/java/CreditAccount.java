public class CreditAccount extends Account {
    private final Money overdraft;

    public CreditAccount(String number, String owner, Money balance, Money overdraft,
                         FeePolicy feePolicy, Tariff tariff, ClientStatus status,
                         TimeSource timeSource, RandomSource randomSource, TransactionRepository transactionRepository) {
        super(number, owner, balance, feePolicy, tariff, status, timeSource, randomSource, transactionRepository);
        this.overdraft = overdraft;
    }

    @Override
    public Money withdrawLimit() { return balance.plus(overdraft); }

    @Override
    protected double maxNegativeBalance() { return overdraft.getAmount(); }
}