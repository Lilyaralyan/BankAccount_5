public class PercentFeePolicy implements FeePolicy {
    private final double percent;

    public PercentFeePolicy(double percent) {
        if (percent < 0) throw new IllegalArgumentException("Процент не может быть отрицательным");
        this.percent = percent;
    }

    @Override
    public Money fee(Money sum) {
        return new Money(sum.getAmount() * percent / 100, sum.getCurrency());
    }
}