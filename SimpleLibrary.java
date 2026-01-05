import java.io.*;
import java.util.*;

class User {
    String username;
    String pin;
    float balance;
    String[] transactionHistory = new String[5];
    int historyCount = 0;

    public User(String username, String pin, float balance) {
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public synchronized void deposit(float amount) {
        balance += amount;
        System.out.printf("Deposited %.2f. New Balance: %.2f\n", amount, balance);
        addToHistory(String.format("Deposited: %.2f", amount));
    }

    public synchronized void withdraw(float amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.printf("Withdrew %.2f. New Balance: %.2f\n", amount, balance);
            addToHistory(String.format("Withdrew: %.2f", amount));
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public synchronized void balanceInquiry() {
        System.out.printf("Your balance is: %.2f\n", balance);
    }

    public synchronized void changePin(Scanner scanner) {
        try {
            System.out.print("Enter your old PIN: ");
            String oldPin = scanner.next();

            if (validatePin(oldPin)) {
                System.out.print("Enter new PIN: ");
                String newPin = scanner.next();
                this.pin = newPin;
                System.out.println("PIN changed successfully.");
            } else {
                System.out.println("Incorrect PIN.");
            }
        } catch (Exception e) {
            System.out.println("Error changing PIN: " + e.getMessage());
        }
    }

    public synchronized void miniStatement() {
        System.out.println("\nMini Statement:");
        int count = Math.min(historyCount, 5);
        for (int i = 0; i < count; i++) {
            System.out.println(transactionHistory[i]);
        }
    }

    private void addToHistory(String entry) {
        transactionHistory[historyCount % 5] = entry;
        historyCount++;
    }

    public String toFileString() {
        return username + "," + pin + "," + balance;
    }

    public static User fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 3) return null;
        return new User(parts[0], parts[1], Float.parseFloat(parts[2]));
    }
}

class ATM implements Runnable {
    private User user;
    private Scanner scanner = new Scanner(System.in);

    public ATM(User user) {
        this.user = user;
    }

    public void run() {
        try {
            atmMenu();
        } catch (Exception e) {
            System.out.println("ATM session error: " + e.getMessage());
        }
    }

    public void atmMenu() throws Exception {
        int choice;
        float amount;

        while (true) {
            try {
                System.out.println("\nATM Menu:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Balance Inquiry");
                System.out.println("4. Mini Statement");
                System.out.println("5. Change PIN");
                System.out.println("6. Logout");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        amount = scanner.nextFloat();
                        user.deposit(amount);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        amount = scanner.nextFloat();
                        user.withdraw(amount);
                        break;
                    case 3:
                        user.balanceInquiry();
                        break;
                    case 4:
                        user.miniStatement();
                        break;
                    case 5:
                        user.changePin(scanner);
                        break;
                    case 6:
                        System.out.println("Logging out...");
                        ATMSystem.saveUsers(); // Save on logout
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers only.");
                scanner.nextLine(); // Clear buffer
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}

public class ATMSystem {
    static ArrayList<User> users = new ArrayList<>();
    static final String FILE_NAME = "users.txt";

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        loadUsers();

        while (true) {
            try {
                System.out.println("Welcome to ATM System");

                System.out.print("Enter username: ");
                String username = scanner.next();

                User loggedInUser = null;
                for (User user : users) {
                    if (user.username.equals(username)) {
                        System.out.print("Enter PIN: ");
                        String pin = scanner.next();

                        if (user.validatePin(pin)) {
                            loggedInUser = user;
                            break;
                        } else {
                            System.out.println("Incorrect PIN.\n");
                            throw new Exception("Authentication failed.");
                        }
                    }
                }

                if (loggedInUser == null) {
                    System.out.println("User not found / Do not enter special character.\n");
                } else {
                    System.out.println("Login successful.");
                    Thread sessionThread = new Thread(new ATM(loggedInUser));
                    sessionThread.start();
                    sessionThread.join(); // Wait for logout
                    System.out.println("Session ended. Returning to login screen...\n");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please try again.\n");
                scanner.nextLine(); // clear buffer
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            users.clear();
            while ((line = br.readLine()) != null) {
                User user = User.fromFileString(line);
                if (user != null) users.add(user);
            }
        } catch (IOException e) {

            users.add(new User("user1", "1234", 10000));
            users.add(new User("user2", "5678", 3000));
            users.add(new User("user3", "4321", 50000));
            users.add(new User("user4", "9876", 3000));
            saveUsers(); // Save them for next time
        }
    }

    public static void saveUsers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (User user : users) {
                pw.println(user.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Failed to save users: " + e.getMessage());
        }
    }
}
