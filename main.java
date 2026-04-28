import java.util.*;


class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private String accountType;
    private String status;
    private int pin;

    public Account(int accountNumber, String holderName, double balance,
                   String accountType, String status, int pin) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.accountType = accountType;
        this.status = status;
        this.pin = pin;
    }

    public int getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public int getPin() { return pin; }

    public void deposit(double amt) {
        balance += amt;
    }

    public boolean withdraw(double amt) {
        if (balance >= amt) {
            balance -= amt;
            return true;
        }
        return false;
    }
}


class Transaction {
    int txnId;
    int fromAccount;
    int toAccount;
    double amount;
    String type;
    long timestamp;
    String status;

    public Transaction(int txnId, int fromAccount, int toAccount,
                       double amount, String type, long timestamp, String status) {
        this.txnId = txnId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.type = type;
        this.timestamp = timestamp;
        this.status = status;
    }

    public void display() {
        System.out.println(type + " | " + amount + " | " + status);
    }
}


class Customer {
    int customerId;
    String name;
    long phone;
    List<Account> accounts;

    public Customer(int customerId, String name, long phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }
}


class Bank {
    int bankCode;
    String name;
    List<Account> accounts;

    public Bank(int bankCode, String name) {
        this.bankCode = bankCode;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void removeAccount(int accNo) {
        accounts.removeIf(acc -> acc.getAccountNumber() == accNo);
    }
}


class MiniStatement {
    int accountNumber;
    List<Transaction> transactions;

    public MiniStatement(int accountNumber) {
        this.accountNumber = accountNumber;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public void show() {
        for (Transaction t : transactions) {
            t.display();
        }
    }
}


public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Account> accounts = new ArrayList<>();
    static List<Transaction> transactions = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<MiniStatement> miniStatements = new ArrayList<>();

    static int accCounter = 100;
    static int txnCounter = 1;
    static int custCounter = 1;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Get Balance");
            System.out.println("5. View Statement");
            System.out.println("6. Close Account");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: getBalance(); break;
                case 5: viewStatement(); break;
                case 6: closeAccount(); break;
                case 7: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }

   
    public static void createAccount() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        long phone = sc.nextLong();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        int accNo = accCounter++;

        Account acc = new Account(accNo, name, 0.0, "Savings", "Active", pin);
        accounts.add(acc);

        Customer cust = new Customer(custCounter++, name, phone);
        cust.addAccount(acc);
        customers.add(cust);

        miniStatements.add(new MiniStatement(accNo));

        System.out.println("Account created. Account No: " + accNo);
    }

    
    public static Account authenticate() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();

        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo && acc.getPin() == pin) {
                return acc;
            }
        }
        System.out.println("Authentication Failed");
        return null;
    }

    
    public static void deposit() {
        Account acc = authenticate();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();

            acc.deposit(amt);

            Transaction t = new Transaction(txnCounter++, acc.getAccountNumber(),
                    acc.getAccountNumber(), amt, "DEPOSIT",
                    System.currentTimeMillis(), "SUCCESS");

            transactions.add(t);
            addToMiniStatement(acc.getAccountNumber(), t);

            System.out.println("Deposit successful");
        }
    }

   
    public static void withdraw() {
        Account acc = authenticate();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();

            if (acc.withdraw(amt)) {

                Transaction t = new Transaction(txnCounter++, acc.getAccountNumber(),
                        acc.getAccountNumber(), amt, "WITHDRAW",
                        System.currentTimeMillis(), "SUCCESS");

                transactions.add(t);
                addToMiniStatement(acc.getAccountNumber(), t);

                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Insufficient balance");
            }
        }
    }

   
    public static void getBalance() {
        Account acc = authenticate();
        if (acc != null) {
            System.out.println("Balance: " + acc.getBalance());
        }
    }

    
    public static void viewStatement() {
        Account acc = authenticate();
        if (acc != null) {
            for (MiniStatement ms : miniStatements) {
                if (ms.accountNumber == acc.getAccountNumber()) {
                    ms.show();
                }
            }
        }
    }

 
    public static void closeAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        accounts.removeIf(acc -> acc.getAccountNumber() == accNo);
        System.out.println("Account closed");
    }

    
    public static void addToMiniStatement(int accNo, Transaction t) {
        for (MiniStatement ms : miniStatements) {
            if (ms.accountNumber == accNo) {
                ms.addTransaction(t);
            }
        }
    }
}