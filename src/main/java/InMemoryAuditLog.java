import java.util.ArrayList;
import java.util.List;

public class InMemoryAuditLog implements AuditLog {
    private final List<String> logs = new ArrayList<>();

    @Override
    public void log(String message) {
        logs.add(message);
        System.out.println("[AUDIT] " + message);
    }

    public List<String> getLogs() {
        return List.copyOf(logs);
    }
}