import java.util.ArrayList;
import java.util.Scanner;

// Stores one transaction (type, amount and balance after it)
class Transaction {
    private String type;
    private double amount;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public String toString() {
        return type + " | Amount: " + amount + " | Balance: " + balanceAfter;
    }
}

// Stores account details: user id, pin, balance and transaction history
class Account {
    private String userId;
    private String pin;
    private double balance;
    private ArrayList<Transaction> history = new ArrayList<>();

    public Account(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    public String getUserId() { return userId; }
    public double getBalance() { return balance; }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void deposit(double amount) {
        balance += amount;
        history.add(new Transaction("Deposit", amount, balance));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        history.add(new Transaction("Withdraw", amount, balance));
        return true;
    }

    public void addTransferOut(double amount, String toUser) {
        balance -= amount;
        history.add(new Transaction("Transfer to " + toUser, amount, balance));
    }

    public void addTransferIn(double amount, String fromUser) {
        balance += amount;
        history.add(new Transaction("Transfer from " + fromUser, amount, balance));
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }
}

// Stores all accounts and finds an account by user id
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public Bank() {
        accounts.add(new Account("user1", "1234", 5000));
        accounts.add(new Account("user2", "5678", 3000));
    }

    public Account findAccount(String userId) {
        for (Account a : accounts) {
            if (a.getUserId().equals(userId)) {
                return a;
            }
        }
        return null;
    }
}

// Shows the menu and handles the user's choices
class ATM {
    private Bank bank;
    private Scanner sc;

    public ATM(Bank bank, Scanner sc) {
        this.bank = bank;
        this.sc = sc;
    }

    private double readAmount() {
        System.out.print("Enter amount: ");
        if (!sc.hasNextDouble()) {
            sc.next();
            return -1;
        }
        return sc.nextDouble();
    }

    public void start() {
        System.out.println("=== Welcome to the ATM ===");
        System.out.print("Enter User ID: ");
        String userId = sc.next();
        System.out.print("Enter PIN: ");
        String pin = sc.next();

        Account account = bank.findAccount(userId);
        if (account == null || !account.checkPin(pin)) {
            System.out.println("Invalid User ID or PIN. Access denied.");
            return;
        }

        System.out.println("Login successful. Welcome, " + userId + "!");
        int choice;
        do {
            System.out.println("\n1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");
            System.out.print("Choose an option: ");

            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Please enter a valid option.");
                choice = 0;
                continue;
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("--- Transaction History ---");
                    account.showHistory();
                    break;
                case 2:
                    double w = readAmount();
                    if (w <= 0) {
                        System.out.println("Invalid amount.");
                    } else if (account.withdraw(w)) {
                        System.out.println("Please collect your cash: " + w);
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;
                case 3:
                    double d = readAmount();
                    if (d <= 0) {
                        System.out.println("Invalid amount.");
                    } else {
                        account.deposit(d);
                        System.out.println("Deposit successful: " + d);
                    }
                    break;
                case 4:
                    System.out.print("Enter receiver User ID: ");
                    String toId = sc.next();
                    Account receiver = bank.findAccount(toId);
                    if (receiver == null || toId.equals(userId)) {
                        System.out.println("Invalid receiver.");
                        break;
                    }
                    double t = readAmount();
                    if (t <= 0) {
                        System.out.println("Invalid amount.");
                    } else if (t > account.getBalance()) {
                        System.out.println("Insufficient balance.");
                    } else {
                        account.addTransferOut(t, toId);
                        receiver.addTransferIn(t, userId);
                        System.out.println("Transferred " + t + " to " + toId);
                    }
                    break;
                case 5:
                    System.out.println("Current balance: " + account.getBalance());
                    break;
                case 6:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 6);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        ATM atm = new ATM(bank, sc);
        atm.start();
        sc.close();
    }
}
