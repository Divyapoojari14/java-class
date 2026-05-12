class BankAccount {
    String accountHolder;
    double balance;
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.accountHolder = "Divya";
        acc1.balance = 1000;
        acc1.displayDetails();
        acc1.deposit(500);
        acc1.withdraw(300);
        acc1.withdraw(2000);
        acc1.displayDetails();
    }
}