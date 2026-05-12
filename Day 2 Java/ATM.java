class ATM {
    private double balance;
    public ATM(double initialBalance) {
        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
        }
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    public static void main(String[] args) {
        ATM atm1 = new ATM(5000);
        atm1.checkBalance();
        atm1.withdraw(2000);
        atm1.withdraw(4000);  
        atm1.checkBalance();
    }
}