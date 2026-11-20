public class BankAccount {
    private String owner;
    private double balance;
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }
    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Некорректная сумма");
        } else {
            balance += amount;
        }
    }
    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Некорректная сумма");
        } else if (amount > balance) {
            System.out.println("Недостаточно средств");
        } else {
            balance -= amount;
        }
    }
    public double getBalance() {
        return balance;
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount("s", 100.0);
        account.withdraw(10000.0);
        account.deposit(-200.0);
        account.deposit(500.0);
        account.withdraw(350.0);
        System.out.println("Итоговый баланс: " + account.getBalance());
    }
}
