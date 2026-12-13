public class AccountOpeningFacade {
    private final ClientValidator validator = new ClientValidator();
    private final AccountCreator creator = new AccountCreator();
    private final CardIssuer cardIssuer = new CardIssuer();
    private final Notifier notifier = new Notifier();

    public void openAccount(String clientName) {
        System.out.println("--- Начинаем открытие счета для " + clientName + " ---");
        validator.validate(clientName);
        creator.create(clientName);
        cardIssuer.issueCard(clientName);
        notifier.notify(clientName);
        System.out.println("--- Счет успешно открыт ---");
    }
}