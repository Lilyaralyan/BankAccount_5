public class RealHistoryService implements HistoryService {
    public RealHistoryService() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[REAL] История загружена из базы");
    }

    @Override
    public String getHistory() {
        return "Список операций: ...";
    }
}