import java.time.LocalDateTime;

public final class Transaction {
    public enum Type { DEPOSIT, WITHDRAW, FEE }

    private final String id;
    private final Type type;
    private final Money amount;
    private final LocalDateTime date;

    public Transaction(String id, Type type, Money amount, LocalDateTime date) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID не может быть пустым");
        if (type == null) throw new IllegalArgumentException("Тип не может быть null");
        if (amount == null) throw new IllegalArgumentException("Сумма не может быть null");
        if (amount.getAmount() <= 0) throw new IllegalArgumentException("Сумма должна быть > 0");
        if (date == null) throw new IllegalArgumentException("Дата не может быть null");

        this.id = id;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getId() { return id; }
    public Type getType() { return type; }
    public Money getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        return String.format("[%s] %s %s (ID: %s)", date, type, amount, id);
    }
}