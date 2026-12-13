public interface AccountFactory {
    Account create(String type, String number, String owner, Money balance);
}