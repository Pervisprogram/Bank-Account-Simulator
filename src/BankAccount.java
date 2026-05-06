import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final String accountNumber;
    private BigDecimal balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = BigDecimal.ZERO;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount));
    }

    public void withdraw(BigDecimal amount) {
        validateAmount(amount);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Недостаточно средств!");
        }
        balance = balance.subtract(amount);
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount));
    }

    public void transfer(BankAccount target, BigDecimal amount) {
        this.withdraw(amount);
        target.deposit(amount);
        transactions.add(new Transaction(TransactionType.TRANSFER, amount));
    }

    public void printTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("Нет операций.");
            return;
        }
        transactions.forEach(System.out::println);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше 0");
        }
    }
}