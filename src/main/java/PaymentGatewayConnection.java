public interface PaymentGatewayConnection {
    void processOperation(String operation);
    void reset();
}