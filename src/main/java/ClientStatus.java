public final class ClientStatus {
    private final String name;

    public ClientStatus(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название статуса не может быть пустым");
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}