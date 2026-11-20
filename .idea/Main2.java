public class Main2 {
    static class BankAccount {
        private final String accountNumber;
        public BankAccount(String accountNumber) {
            this.accountNumber = accountNumber;
        }
        public String getAccountNumber() {
            return accountNumber;
        }
        public void changeAccountNumber(String newNumber) {
            // accountNumber = newNumber;
        }
    }
    static class Parent {
        public final void displayMessage() {
            System.out.println("This is a final method");
        }
    }
    static class Child extends Parent {
        // @Override
        // public void displayMessage() {
        //     System.out.println("Trying to override");
        // }
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount("sdfghfregrgdf");
        System.out.println("Номер счёта: " + account.getAccountNumber());

        Child child = new Child();
        child.displayMessage();
    }
}
