public class FixedMinFeePolicy implements FeePolicy {
    private final double fixed;
    private final double min;

    public FixedMinFeePolicy(double fixed, double min) {
        if (fixed < 0 || min < 0) throw new IllegalArgumentException("Суммы не могут быть отрицательными");
        this.fixed = fixed;
        this.min = min;
    }

    @Override
    public Money fee(Money sum) {
        return new Money(Math.max(fixed, min), sum.getCurrency());
    }
}