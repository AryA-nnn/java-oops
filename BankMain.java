public class BankMain{
    public static void main(String[] args) {
        BankAccount Aryan = new BankAccount("Aryan");
        BankAccount Arya = new BankAccount("Arya");
        SavingsAccount Ram = new SavingsAccount("Ram");

        Ram.deposit(1000);
        Ram.addInterest();
        Ram.getBalance();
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