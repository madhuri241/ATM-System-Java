import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Transaction {
    private String type;
    private double amount;
    private String dateTime;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public String toString() {
        return dateTime + " | " + type + " | " + String.format("%.2f", amount);
    }
}

class BankAccount {
    private String accHolder;
    private String accType;
    private double balance;
    private final int pin;
    private static final int MAX_PIN_ATTEMPTS = 3;
    private List<Transaction> history = new ArrayList<>();

    BankAccount(String accHolder, String accType, double balance, int pin) {
        this.accHolder = accHolder;
        this.accType = accType;
        this.balance = balance;
        this.pin = pin;
    }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add(new Transaction("Deposit", amount));
            System.out.printf("Deposited: %.2f%n", amount);
            showBalance();
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add(new Transaction("Withdraw", amount));
            System.out.printf("Withdrawn: %.2f%n", amount);
            showBalance();
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void showBalance() {
        System.out.printf("Current Balance: %.2f%n", balance);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("\n----- Transaction History -----");
            history.forEach(System.out::println);
        }
    }

    public void calculateInterest() {
        if (accType.equalsIgnoreCase("Savings")) {
            double interest = balance * 0.04; // 4% annual interest
            System.out.printf("Estimated annual interest: %.2f%n", interest);
        } else {
            System.out.println("Interest calculation is only for Savings accounts.");
        }
    }

    public String getAccHolder() {
        return accHolder;
    }

    public boolean authenticate(Scanner sc) {
        int attempts = 0;
        while (attempts < MAX_PIN_ATTEMPTS) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();
            if (verifyPin(enteredPin)) {
                return true;
            } else {
                attempts++;
                System.out.println("Incorrect PIN. Attempts left: " + (MAX_PIN_ATTEMPTS - attempts));
            }
        }
        return false;
    }
}

public class code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String accHolder = sc.nextLine();

        System.out.print("Enter account type (Savings/Current): ");
        String accType = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        System.out.print("Set your 4-digit PIN: ");
        int userPin = sc.nextInt();

        BankAccount account = new BankAccount(accHolder, accType, balance, userPin);

        System.out.println("\n------ ATM System ------");
        if (!account.authenticate(sc)) {
            System.out.println("Account locked due to multiple failed attempts.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n------------------------------");
            System.out.println("Welcome " + account.getAccHolder() + "!");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            System.out.println("------------------------------");

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    account.showBalance();
                    break;
                case 4:
                    account.showHistory();
                    break;
                case 5:
                    account.calculateInterest();
                    break;
                case 6:
                    System.out.println("Thank you for using our ATM. Bye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        sc.close();
    }
}
