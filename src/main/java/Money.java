public final class Money {
    private final double amount;
    private final String currency;

    public Money(double amount, String currency) {
        if (amount < 0) throw new IllegalArgumentException("Сумма не может быть отрицательной");
        if (currency == null || currency.isBlank()) throw new IllegalArgumentException("Валюта не может быть пустой");
        this.amount = amount;
        this.currency = currency;
    }

    private Money(double amount, String currency, boolean allowNegative) {
        if (currency == null || currency.isBlank()) throw new IllegalArgumentException("Валюта не может быть пустой");
        this.amount = amount;
        this.currency = currency;
    }

    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }

    public Money plus(Money other) {
        if (!this.currency.equals(other.currency)) throw new IllegalArgumentException("Нельзя складывать разные валюты");
        return new Money(this.amount + other.amount, this.currency, true);
    }

    public Money minus(Money other) {
        if (!this.currency.equals(other.currency)) throw new IllegalArgumentException("Нельзя вычитать разные валюты");
        return new Money(this.amount - other.amount, this.currency, true);
    }

    public boolean isGreaterThan(Money other) {
        if (!this.currency.equals(other.currency)) throw new IllegalArgumentException("Разные валюты");
        return this.amount > other.amount;
    }

    public boolean isLessThan(Money other) {
        if (!this.currency.equals(other.currency)) throw new IllegalArgumentException("Разные валюты");
        return this.amount < other.amount;
    }

    @Override
    public String toString() { return String.format("%.2f %s", amount, currency); }
}