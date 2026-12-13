import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LazyHistoryProxyTest {
    @Test
    void тест_ленивой_загрузки() {
        long start = System.currentTimeMillis();

       HistoryService proxy = new LazyHistoryProxy();

        long creationTime = System.currentTimeMillis() - start;
        assertTrue(creationTime < 500, "Создание заместителя не должно занимать много времени");

        assertNotNull(proxy.getHistory());

        long startSecond = System.currentTimeMillis();
        proxy.getHistory();
        long secondTime = System.currentTimeMillis() - startSecond;

        assertTrue(secondTime < 500, "Повторное обращение должно быть мгновенным (из кеша)");
    }
}