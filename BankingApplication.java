
// Banking Application - OOP Version

import java.util.*;

class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount!");
        }
    }
}

class Customer {
    private String name;
    private String customerId;
    private Account account;

    public Customer(String name, String customerId, String accountNumber) {
        this.name = name;
        this.customerId = customerId;
        this.account = new Account(accountNumber);
    }

    public Account getAccount() {
        return account;
    }

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return customerId;
    }
}

class Bank {
    private Map<String, Customer> customers = new HashMap<>();

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        System.out.println("Customer added successfully.");
    }

    public Customer findCustomer(String customerId) {
        return customers.get(customerId);
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("Welcome to Banking Application!");

        while (true) {
            System.out.println("\n1. Add Customer");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter customer ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter account number: ");
                    String accNo = sc.nextLine();

                    Customer customer = new Customer(name, id, accNo);
                    bank.addCustomer(customer);
                    break;

                case 2:
                    System.out.print("Enter customer ID: ");
                    String cidDeposit = sc.nextLine();
                    Customer cDeposit = bank.findCustomer(cidDeposit);

                    if (cDeposit != null) {
                        System.out.print("Enter deposit amount: ");
                        double amt = sc.nextDouble();
                        cDeposit.getAccount().deposit(amt);
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter customer ID: ");
                    String cidWithdraw = sc.nextLine();
                    Customer cWithdraw = bank.findCustomer(cidWithdraw);

                    if (cWithdraw != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double amt = sc.nextDouble();
                        cWithdraw.getAccount().withdraw(amt);
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter customer ID: ");
                    String cidBalance = sc.nextLine();
                    Customer cBalance = bank.findCustomer(cidBalance);

                    if (cBalance != null) {
                        System.out.println("Balance: " + cBalance.getAccount().getBalance());
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Banking Application!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
