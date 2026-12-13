public class NoFeePolicy implements FeePolicy {
    @Override
    public Money fee(Money sum) { return new Money(0, sum.getCurrency()); }
}