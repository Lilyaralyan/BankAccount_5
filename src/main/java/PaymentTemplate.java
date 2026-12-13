import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaymentTemplate implements Cloneable {
    private final String payer;
    private final String recipient;
    private final String purpose;
    private Money amount;
    private LocalDate date;
    private final List<String> tags; // Изменяемый список

    public PaymentTemplate(String payer, String recipient, String purpose, Money amount, LocalDate date) {
        this.payer = payer;
        this.recipient = recipient;
        this.purpose = purpose;
        this.amount = amount;
        this.date = date;
        this.tags = new ArrayList<>();
    }

    // Конструктор для копирования
    private PaymentTemplate(PaymentTemplate source) {
        this.payer = source.payer;
        this.recipient = source.recipient;
        this.purpose = source.purpose;
        this.amount = source.amount;
        this.date = source.date;
        // ГЛУБОКОЕ КОПИРОВАНИЕ: создаем новый список, чтобы копия не делила его с образцом
        this.tags = new ArrayList<>(source.tags);
    }

    public PaymentTemplate copy() {
        return new PaymentTemplate(this);
    }

    public void setAmount(Money amount) { this.amount = amount; }
    public void setDate(LocalDate date) { this.date = date; }
    public void addTag(String tag) { this.tags.add(tag); }
    public List<String> getTags() { return tags; }

    public Money getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getPurpose() { return purpose; }

    @Override
    public String toString() {
        return String.format("Платеж: %s -> %s, Сумма: %s, Дата: %s, Теги: %s",
                payer, recipient, amount, date, tags);
    }
}