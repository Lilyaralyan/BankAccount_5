public class LazyHistoryProxy implements HistoryService {
    private RealHistoryService realService;

    public LazyHistoryProxy() {
        // Конструктор пустой, мы НЕ создаем RealHistoryService здесь!
    }

    @Override
    public String getHistory() {
        if (realService == null) {
            System.out.println("[PROXY] Первое обращение. Загружаем...");
            realService = new RealHistoryService();
        }
        return realService.getHistory();
    }
}