import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Тестовый запуск ---");

        TimeSource realTime = LocalDateTime::now;
        RandomSource realRandom = () -> UUID.randomUUID().toString();
        TransactionRepository realRepo = new TransactionRepository() {
            private final List<Transaction> list = new ArrayList<>();
            public void save(Transaction t) { list.add(t); }
            public List<Transaction> findAll() { return List.copyOf(list); }
        };

        AuditLog auditLog = new InMemoryAuditLog();
        Bank bank = new Bank(auditLog);

        FeePolicy noFee = new NoFeePolicy();
        Tariff standard = new Tariff("Стандартный");
        ClientStatus regular = new ClientStatus("Обычный клиент");

        Account debit = new DebitAccount(
                "40817810000000000001", "Макаров Артём", new Money(5000, "RUB"),
                noFee, standard, regular,
                realTime, realRandom, realRepo
        );

        Account credit = new CreditAccount(
                "40817810000000000002", "Романова Елизавета", new Money(500, "RUB"),
                new Money(2000, "RUB"), noFee, standard, regular,
                realTime, realRandom, realRepo
        );

        bank.openAccount(debit);
        bank.openAccount(credit);

        System.out.println("Баланс до: " + debit.getBalance());
        debit.deposit(1500);
        System.out.println("Баланс после пополнения: " + debit.getBalance());

        debit.withdraw(2000);
        System.out.println("Баланс после снятия: " + debit.getBalance());

        System.out.println("История операций:");
        for (Transaction t : debit.getTransactions()) {
            System.out.println("  " + t);
        }

        System.out.println("\nКредитный баланс до: " + credit.getBalance());
        credit.withdraw(1000);
        System.out.println("Кредитный баланс после: " + credit.getBalance());

        System.out.println("\n--- Программа завершилась успешно ---");
    }
}