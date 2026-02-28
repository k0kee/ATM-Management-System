package ATM.Management;


import java.util.*;

class Account {
    private int accountNumber;
    private int pin;
    private double balance;
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public Account(int accountNumber, int pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialBalance;
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean checkPin(int inputPin) {
        return pin == inputPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: " + amount + ", New Balance: " + balance);
        System.out.println("Deposit successful! New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrew: " + amount + ", New Balance: " + balance);
        System.out.println("Withdrawal successful! New balance: " + balance);
    }

    public void printTransactionHistory() {
        System.out.println("Transaction History:");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }
}

public class ATMSystem {

    private static HashMap<Integer, Account> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Welcome to ATM System");

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Register New Account");
            System.out.println("3. Exit");

            int option = readInt("Choose option: ");

            switch (option) {
                case 1 -> login();
                case 2 -> registerAccount();
                case 3 -> {
                    System.out.println("Thank you for using ATM!");
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void login() {
        int accNum = readInt("Enter Account Number: ");
        Account currentAccount = accounts.get(accNum);

        if (currentAccount == null) {
            System.out.println("Account not found!");
            return;
        }

        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3) {
            int pin = readInt("Enter PIN: ");
            if (currentAccount.checkPin(pin)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("Incorrect PIN! Try again.");
                attempts++;
            }
        }

        if (!loggedIn) {
            System.out.println("Too many incorrect PIN attempts.");
            return;
        }

        System.out.println("Login successful!");
        atmMenu(currentAccount);
    }

    private static void registerAccount() {
        int accNum;
        while (true) {
            accNum = readInt("Enter new Account Number: ");
            if (accounts.containsKey(accNum)) {
                System.out.println("Account number already exists!");
            } else break;
        }

        int pin = readInt("Set your PIN: ");
        double balance = readPositiveDouble("Enter initial balance: ");

        Account newAcc = new Account(accNum, pin, balance);
        accounts.put(accNum, newAcc);
        System.out.println("Account registered successfully!");
    }

    private static void atmMenu(Account account) {
        while (true) {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");

            int choice = readInt("Choose option (1-5): ");

            switch (choice) {
                case 1 -> System.out.println("Balance: " + account.getBalance());
                case 2 -> {
                    double amount = readPositiveDouble("Enter deposit amount: ");
                    account.deposit(amount);
                }
                case 3 -> {
                    double amount = readPositiveDouble("Enter withdrawal amount: ");
                    account.withdraw(amount);
                }
                case 4 -> account.printTransactionHistory();
                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Try again.");
            }
        }
    }

    private static double readPositiveDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine());
                if (value <= 0) {
                    System.out.println("Amount must be positive! Try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid decimal number! Try again.");
            }
        }
    }
}
