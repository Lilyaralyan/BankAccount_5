import java.util.concurrent.LinkedBlockingQueue;

public class PaymentGatewayPool {
    private final LinkedBlockingQueue<PaymentGatewayConnection> pool;

    public PaymentGatewayPool(int size) {
        pool = new LinkedBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            pool.add(new RealPaymentGatewayConnection());
        }
    }

    public PaymentGatewayConnection acquire() throws InterruptedException {
        return pool.take();
    }

    public void release(PaymentGatewayConnection connection) {
        connection.reset();
        pool.add(connection);
    }
}