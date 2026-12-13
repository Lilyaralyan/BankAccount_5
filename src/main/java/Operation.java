public class Operation implements ExpenseNode {
    private final String name;
    private final double amount;

    public Operation(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }
}