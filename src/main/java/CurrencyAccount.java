public class CurrencyAccount extends Account {
    public CurrencyAccount(String number, String owner, Money balance,
                           FeePolicy feePolicy, Tariff tariff, ClientStatus status,
                           TimeSource timeSource, RandomSource randomSource, TransactionRepository transactionRepository) {
        super(number, owner, balance, feePolicy, tariff, status, timeSource, randomSource, transactionRepository);
    }

    @Override
    public Money withdrawLimit() { return balance; }
}