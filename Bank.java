
import java.util.Scanner;
class Bank {
    static String bankName;
    static int totalAccounts;
    private String name;
    private int accountNumber;
    private double balance;

    static {
        bankName = "ABC Bank";
        totalAccounts = 0;
        System.out.println("Welcome to " + bankName);
    }

    Bank(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        totalAccounts++;
    }

    public String getName() {
        return name;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn successfully");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void display() {
        System.out.println("\nAccount Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
    }

    static void showTotalAccounts() {
        System.out.println("Total Accounts: " + totalAccounts);
    }
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank b1 = new Bank("Arun", 101, 5000);

        int choice;

        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Details");
            System.out.println("4. Total Accounts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    b1.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    b1.withdraw(sc.nextDouble());
                    break;

                case 3:
                    b1.display();
                    break;

                case 4:
                    Bank.showTotalAccounts();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}



