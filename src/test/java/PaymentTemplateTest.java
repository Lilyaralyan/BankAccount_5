import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PaymentTemplateTest {

    @Test
    void тест_копирования_шаблона() {
        // 1. Создаем образец (шаблон)
        PaymentTemplate original = new PaymentTemplate(
                "ООО Ромашка", "ООО Лютик", "Аренда",
                new Money(10000, "RUB"), LocalDate.of(2023, 1, 1)
        );
        original.addTag("Регулярный");
        original.addTag("Аренда");

        // 2. Копируем
        PaymentTemplate copy = original.copy();

        // 3. Меняем ТОЛЬКО копию (сумма и дата)
        copy.setAmount(new Money(12000, "RUB"));
        copy.setDate(LocalDate.of(2023, 2, 1));
        copy.addTag("Февраль");

        // 4. Проверяем, что изменения в копии не затронули образец
        assertEquals(10000, original.getAmount().getAmount(), 0.01);
        assertEquals(LocalDate.of(2023, 1, 1), original.getDate());
        assertEquals(2, original.getTags().size());

        assertEquals(12000, copy.getAmount().getAmount(), 0.01);
        assertEquals(LocalDate.of(2023, 2, 1), copy.getDate());
        assertEquals(3, copy.getTags().size()); // Был "Февраль"
    }
}