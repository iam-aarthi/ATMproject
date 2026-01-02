import java.util.*;

class ATM {
    String accountType, name, accountNumber, mobile;
    String cardNumber;
    int pin;
    double balance = 0;
    ArrayList<String> statement = new ArrayList<>();

    ATM(String accountType, String name, String accountNumber, String mobile, int pin, String cardNumber) {
        this.accountType = accountType;
        this.name = name;
        this.accountNumber = accountNumber;
        this.mobile = mobile;
        this.pin = pin;
        this.cardNumber = cardNumber;
        this.balance = 0.0;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            statement.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            statement.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    void printStatement() {
        System.out.println("----- Account Statement -----");
        System.out.println("Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Mobile: " + mobile);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Transactions:");
        for (String s : statement) {
            System.out.println(s);
        }
        System.out.println("------------------------------");
    }
}

public class ATMProject {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<ATM> users = new ArrayList<>();
    static Random rand = new Random();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ATM SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                registerUser();
            } else if (choice == 2) {
                loginUser();
            } else if (choice == 3) {
                System.out.println("Thank you for using ATM!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    public static void registerUser() {
        System.out.print("Enter Account Type (Savings/Current): ");
        String accType = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();


        String accNo;
        while (true) {
            System.out.print("Enter Account Number: ");
            accNo = sc.nextLine();
            if (accNo.matches("\\d{13}")) {
                break;
            } else {
                System.out.println("Invalid! Account number must be exactly 13 digits.");
            }
        }


        String mobile;
        while (true) {
            System.out.print("Enter Mobile Number: ");
            mobile = sc.nextLine();
            if (mobile.matches("\\d{10}")) {
                break;
            } else {
                System.out.println("Invalid! Mobile number must be exactly 10 digits.");
            }
        }


        int pin, confirmPin;
        while (true) {
            System.out.print("Set 4-digit PIN: ");
            pin = sc.nextInt();
            System.out.print("Confirm PIN: ");
            confirmPin = sc.nextInt();
            if (pin == confirmPin && String.valueOf(pin).length() == 4) {
                break;
            } else {
                System.out.println("PIN Not 4 digits! Try again.");
            }
        }


        String cardNumber;
        while (true) {
            cardNumber = String.valueOf(1000 + rand.nextInt(9000)); // 1000–9999
            boolean exists = false;
            for (ATM u : users) {
                if (u.cardNumber.equals(cardNumber)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) break; // unique found
        }

        ATM user = new ATM(accType, name, accNo, mobile, pin, cardNumber);
        users.add(user);

        System.out.println("Registration Successful!");
        System.out.println("Card Number: " + cardNumber);
    }


    public static void loginUser() {
        System.out.print("Enter Card Number: ");
        String cardNo = sc.nextLine();
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        ATM foundUser = null;
        for (ATM u : users) {
            if (u.cardNumber.equals(cardNo) && u.pin == pin) {
                foundUser = u;
                break;
            }
        }

        if (foundUser != null) {
            System.out.println("Login Successful!");
            atmMenu(foundUser);
        } else {
            System.out.println("Invalid Card Number or PIN!");
        }
    }


    public static void atmMenu(ATM user) {
        while (true) {
            System.out.println("\n***ATM MENU***");
            System.out.println("1. Cash Deposit");
            System.out.println("2. Cash Withdraw");
            System.out.println("3. Balance Enquiry");
            System.out.println("4. Statement");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter your PIN: ");
                int pinCheck = sc.nextInt();
                if (pinCheck == user.pin) {
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    user.deposit(amount);
                } else {
                    System.out.println("Invalid PIN!");
                }

            } else if (choice == 2) {
                System.out.print("Enter your PIN: ");
                int pinCheck = sc.nextInt();
                if (pinCheck == user.pin) {
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    user.withdraw(amount);
                } else {
                    System.out.println("Invalid PIN!");
                }

            } else if (choice == 3) {
                System.out.print("Enter your PIN: ");
                int pinCheck = sc.nextInt();
                if (pinCheck == user.pin) {
                    user.checkBalance();
                } else {
                    System.out.println("Invalid PIN!");
                }

            } else if (choice == 4) {
                System.out.print("Enter your PIN: ");
                int pinCheck = sc.nextInt();
                if (pinCheck == user.pin) {
                    user.printStatement();
                } else {
                    System.out.println(" Invalid PIN!");
                }

            } else if (choice == 5) {
                System.out.println("Exiting ATM menu...");
                break;
            } else {
                System.out.println(" Invalid choice!");
            }
        }
    }
}
