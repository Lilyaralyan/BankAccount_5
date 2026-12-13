import java.util.ArrayList;
import java.util.List;

public class Category implements ExpenseNode {
    private final String name;
    private final List<ExpenseNode> children = new ArrayList<>();

    public Category(String name) {
        this.name = name;
    }

    public void add(ExpenseNode node) {
        // Проверка на добавление самого себя (защита от цикла)
        if (node == this) {
            throw new IllegalArgumentException("Нельзя добавить категорию в саму себя");
        }
        children.add(node);
    }

    @Override
    public double getAmount() {
        double sum = 0;
        for (ExpenseNode child : children) {
            sum += child.getAmount();
        }
        return sum;
    }
}