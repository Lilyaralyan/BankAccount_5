import java.util.Arrays;

public class Bank {
    private Account[] accounts;
    private int count;
    private final AuditLog auditLog;

    public Bank(AuditLog auditLog) {
        this.accounts = new Account[10];
        this.count = 0;
        this.auditLog = auditLog;
    }

    public void openAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Счёт не может быть null");
        }
        if (count >= accounts.length) {
            accounts = Arrays.copyOf(accounts, accounts.length * 2);
        }
        accounts[count++] = account;

        auditLog.log("Открыт счет: " + account.getNumber());
    }

    public int size() {
        return count;
    }

    public Account findByNumber(String number) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getNumber().equals(number)) {
                return accounts[i];
            }
        }
        return null;
    }

    public Money totalBalance() {
        if (count == 0) {
            return new Money(0, "RUB");
        }
        Money total = new Money(0, "RUB");
        for (int i = 0; i < count; i++) {
            total = total.plus(accounts[i].getBalance());
        }
        return total;
    }

    public boolean blockByNumber(String number) {
        Account acc = findByNumber(number);
        if (acc == null) {
            return false;
        }
        acc.block();
        return true;
    }

    public Account[] accountsBelowMinBalance() {
        Account[] result = new Account[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (accounts[i].getBalance().getAmount() < Account.MIN_BALANCE) {
                result[found++] = accounts[i];
            }
        }
        return Arrays.copyOf(result, found);
    }

    public Account[] getAccounts() {
        return Arrays.copyOf(accounts, count);
    }
}