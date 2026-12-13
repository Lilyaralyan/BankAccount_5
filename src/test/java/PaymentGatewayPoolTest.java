import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentGatewayPoolTest {

    @Test
    void тест_сравнения_скорости_с_пулом_и_без() throws InterruptedException {
        int operations = 1000;

        long startWithout = System.currentTimeMillis();
        for (int i = 0; i < operations; i++) {
            PaymentGatewayConnection conn = new RealPaymentGatewayConnection();
            conn.processOperation("op" + i);
        }
        long timeWithout = System.currentTimeMillis() - startWithout;

        long startWith = System.currentTimeMillis();
        PaymentGatewayPool pool = new PaymentGatewayPool(5);
        for (int i = 0; i < operations; i++) {
            PaymentGatewayConnection conn = pool.acquire();
            conn.processOperation("op" + i);
            pool.release(conn);
        }
        long timeWith = System.currentTimeMillis() - startWith;

        System.out.println("Без пула: " + timeWithout + " мс");
        System.out.println("С пулом: " + timeWith + " мс");

        assertTrue(timeWith < timeWithout, "Пул должен работать быстрее");
    }

    @Test
    void тест_очистки_состояния_при_возврате_в_пул() throws InterruptedException {
        PaymentGatewayPool pool = new PaymentGatewayPool(1);

        PaymentGatewayConnection conn = pool.acquire();
        conn.processOperation("Тест");
        assertEquals("Тест", ((RealPaymentGatewayConnection)conn).getLastOperation());

        pool.release(conn);

        PaymentGatewayConnection reusedConn = pool.acquire();
        assertNull(((RealPaymentGatewayConnection)reusedConn).getLastOperation(),
                "Состояние должно быть очищено!");
    }
}