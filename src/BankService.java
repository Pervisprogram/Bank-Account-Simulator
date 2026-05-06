import java.util.HashMap;
import java.util.Map;

public class BankService {

    private final Map<String, BankAccount> accounts = new HashMap<>();

    public void createAccount(String accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            throw new IllegalArgumentException("Аккаунт уже существует!");
        }
        accounts.put(accountNumber, new BankAccount(accountNumber));
    }

    public BankAccount getAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Аккаунт не найден!");
        }
        return account;
    }
}