public class PaymentOrder {
    private final String payer;
    private final String recipient;
    private final Money amount;
    private final String purpose;
    private final boolean urgent;
    private final double commission;

    PaymentOrder(String payer, String recipient, Money amount, String purpose, boolean urgent, double commission) {
        this.payer = payer;
        this.recipient = recipient;
        this.amount = amount;
        this.purpose = purpose;
        this.urgent = urgent;
        this.commission = commission;
    }

    public String getPayer() { return payer; }
    public String getRecipient() { return recipient; }
    public Money getAmount() { return amount; }
    public String getPurpose() { return purpose; }
    public boolean isUrgent() { return urgent; }
    public double getCommission() { return commission; }

    @Override
    public String toString() {
        return String.format("Платеж: %s -> %s, Сумма: %s, Назначение: %s, Срочный: %s, Комиссия: %.2f",
                payer, recipient, amount, purpose, urgent, commission);
    }
}