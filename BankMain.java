public class BankMain {
    public static void main(String[] args) {
        BankAccount Aryan = new CurrentAccount("Aryan");
        BankAccount Arya = new CurrentAccount("Arya");
        SavingsAccount Ram = new SavingsAccount("Ram");
        SavingsAccount Bheem = new SavingsAccount("Bheem");
        BankAccount[] accounts = { new CurrentAccount("A"), new SavingsAccount("B") };

        for (BankAccount a : accounts) {
            a.deposit(500);
            a.withdraw(450);
            a.monthEnd();
            System.out.println("Balance : " + a.getBalance() + " in account " + a.getHolderName());
        }
        Ram.deposit(1000);
        Ram.addInterest();
        System.out.println("Balance: " + Ram.getBalance());
        Bheem.deposit(140);
        Bheem.withdraw(140);
        // Aryan.credit(100000);
        Ram.withdraw(500);
        Ram.withdraw(450);
        Ram.withdraw(400);
        Ram.withdraw(40);
        Ram.withdraw(5000);
        Ram.withdraw(-10);
        Aryan.deposit(500);
        Aryan.deposit(-50);
        Aryan.deposit(0);
        Aryan.withdraw(200);
        Aryan.withdraw(1000);
        Aryan.withdraw(300);
        System.out.println("Balance : " + Aryan.getBalance());
    }
}