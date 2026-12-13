import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpenseCompositeTest {

    @Test
    void тест_подсчета_суммы_в_дереве() {
        // Создаем листья (операции)
        Operation op1 = new Operation("Кофе", 200);
        Operation op2 = new Operation("Обед", 500);
        Operation op3 = new Operation("Такси", 300);

        // Создаем узлы (категории)
        Category food = new Category("Еда");
        food.add(op1);
        food.add(op2);

        Category transport = new Category("Транспорт");
        transport.add(op3);

        Category root = new Category("Все расходы");
        root.add(food);
        root.add(transport);

        // Проверяем сумму
        assertEquals(700, food.getAmount());
        assertEquals(300, transport.getAmount());
        assertEquals(1000, root.getAmount()); // 200+500+300
    }

    @Test
    void тест_защиты_от_цикла() {
        Category root = new Category("Корень");
        assertThrows(IllegalArgumentException.class, () -> root.add(root));
    }
}