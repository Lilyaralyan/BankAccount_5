public class PaymentOrderBuilder {
    private String payer;
    private String recipient;
    private Money amount;
    private String purpose;
    private boolean urgent = false;
    private double commission = 0.0;

    public PaymentOrderBuilder payer(String payer) {
        this.payer = payer;
        return this;
    }

    public PaymentOrderBuilder recipient(String recipient) {
        this.recipient = recipient;
        return this;
    }

    public PaymentOrderBuilder amount(Money amount) {
        this.amount = amount;
        return this;
    }

    public PaymentOrderBuilder purpose(String purpose) {
        this.purpose = purpose;
        return this;
    }

    public PaymentOrderBuilder urgent(boolean urgent) {
        this.urgent = urgent;
        return this;
    }

    public PaymentOrderBuilder commission(double commission) {
        this.commission = commission;
        return this;
    }

    public PaymentOrder build() {
        if (payer == null || payer.isBlank()) throw new IllegalArgumentException("Плательщик обязателен");
        if (recipient == null || recipient.isBlank()) throw new IllegalArgumentException("Получатель обязателен");
        if (amount == null || amount.getAmount() <= 0) throw new IllegalArgumentException("Сумма должна быть больше нуля");
        if (purpose == null || purpose.isBlank()) throw new IllegalArgumentException("Назначение обязательно");

        return new PaymentOrder(payer, recipient, amount, purpose, urgent, commission);
    }
}