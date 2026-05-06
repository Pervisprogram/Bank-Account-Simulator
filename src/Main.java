import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BankService bankService = new BankService();
        Scanner scanner = new Scanner(System.in);

        bankService.createAccount("123");
        bankService.createAccount("456");

        boolean running = true;

        while (running) {
            System.out.println("\n1. Пополнить");
            System.out.println("2. Снять");
            System.out.println("3. Перевести");
            System.out.println("4. Баланс");
            System.out.println("5. История операций");
            System.out.println("6. Выход");
            System.out.print("Выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Номер счета: ");
                        String accDeposit = scanner.nextLine();
                        System.out.print("Сумма: ");
                        BigDecimal depositAmount = scanner.nextBigDecimal();
                        bankService.getAccount(accDeposit).deposit(depositAmount);
                        break;

                    case 2:
                        System.out.print("Номер счета: ");
                        String accWithdraw = scanner.nextLine();
                        System.out.print("Сумма: ");
                        BigDecimal withdrawAmount = scanner.nextBigDecimal();
                        bankService.getAccount(accWithdraw).withdraw(withdrawAmount);
                        break;

                    case 3:
                        System.out.print("Откуда: ");
                        String from = scanner.nextLine();
                        System.out.print("Куда: ");
                        String to = scanner.nextLine();
                        System.out.print("Сумма: ");
                        BigDecimal transferAmount = scanner.nextBigDecimal();
                        bankService.getAccount(from)
                                .transfer(bankService.getAccount(to), transferAmount);
                        break;

                    case 4:
                        System.out.print("Номер счета: ");
                        String accBalance = scanner.nextLine();
                        System.out.println("Баланс: " +
                                bankService.getAccount(accBalance).getBalance());
                        break;

                    case 5:
                        System.out.print("Номер счета: ");
                        String accHistory = scanner.nextLine();
                        bankService.getAccount(accHistory).printTransactions();
                        break;

                    case 6:
                        running = false;
                        break;

                    default:
                        System.out.println("Неверный выбор.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}
