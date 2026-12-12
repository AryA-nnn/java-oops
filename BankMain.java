public class BankMain{
    public static void main(String[] args) {
        BankAccount Aryan = new BankAccount("Aryan");
        BankAccount Arya = new BankAccount("Arya");

        Aryan.deposit(500);
        Aryan.deposit(-50);
        Aryan.withdraw(200);
        Aryan.withdraw(1000);
        Aryan.withdraw(300);
        System.out.println("Balance : " + Aryan.getBalance());
    }
}