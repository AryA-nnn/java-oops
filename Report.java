public class Report {
    public static void main(String[] args) {
        BankAccount Aryan = new CurrentAccount("Aryan");
        SavingsAccount Ram = new SavingsAccount("Ram");
        Aryan.deposit(100);
        Ram.deposit(500);
        Book yours = new Book("Yours", "Sam");
        Book mine = new Book("Mine", "Jay");
        Summarizable[] things = {Aryan, Ram, yours,mine };


        for (Summarizable s : things) {
            System.out.println(s.summary());
        }
    }
    }
