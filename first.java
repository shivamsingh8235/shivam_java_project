class BankAccount {

    private double balance;
      
    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed: Invalid amount");
        } else {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount");
        } else if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
    
    double getBalance() {
        return balance;
    }
}

public class project {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000.0);

        System.out.println("Initial Balance: " + acc.getBalance());

        acc.deposit(500.0);
        acc.withdraw(300.0);

        System.out.println("Final Balance: " + acc.getBalance());
    }
}



