public class ExternalGatewayAdapter implements PaymentGateway {
    private final ExternalGateway externalGateway;

    public ExternalGatewayAdapter(ExternalGateway externalGateway) {
        this.externalGateway = externalGateway;
    }

    @Override
    public void pay(Payment payment) {
        String xml = "<payment><amount>" + payment.getAmount() + "</amount></payment>";

        int code = externalGateway.sendXml(xml);

        if (code != 0) {
            throw new IllegalStateException("Ошибка шлюза, код: " + code);
        }
    }
}