public class SavingsAccount extends BankAccount{
    private double interestRate = 0.04;

    public SavingsAccount(String name){
        super(name);
    }

    public void addInterest() {
        double interest = getBalance() * interestRate;
        credit(interest);
        System.out.println("Amount successfully added with interest your balance : " + getBalance()); 
    }
}