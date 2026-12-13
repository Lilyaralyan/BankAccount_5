public class RealPaymentGatewayConnection implements PaymentGatewayConnection {
    private String lastOperation;
    private int operationCount = 0;

    public RealPaymentGatewayConnection() {
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void processOperation(String operation) {
        this.lastOperation = operation;
        this.operationCount++;
    }

    @Override
    public void reset() {
        this.lastOperation = null;
        this.operationCount = 0;
    }

    public String getLastOperation() { return lastOperation; }
}