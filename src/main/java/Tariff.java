public final class Tariff {
    private final String name;

    public Tariff(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название тарифа не может быть пустым");
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}