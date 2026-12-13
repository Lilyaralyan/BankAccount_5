public interface FeePolicy {
    Money fee(Money sum);
}