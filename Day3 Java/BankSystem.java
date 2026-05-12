class BankAccount {
    private String accountNumber;
    private double balance;
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
    }
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    public double getBalance() {
        return balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
}
class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Savings Withdrawal Successful: " + amount);
        } else {
            System.out.println("Savings Account: Insufficient Balance!");
        }
    }
}
class CurrentAccount extends BankAccount {
    private double overdraftLimit = 1000;
    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Current Withdrawal Successful: " + amount);
        } else {
            System.out.println("Current Account: Overdraft limit exceeded!");
        }
    }
}
class BankSystem {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SA101", 5000);
        BankAccount current = new CurrentAccount("CA101", 3000);
        savings.withdraw(2000);
        savings.withdraw(4000);
        current.withdraw(3500);
        current.withdraw(2000);
        System.out.println("Savings Balance: " + savings.getBalance());
        System.out.println("Current Balance: " + current.getBalance());
    }
}