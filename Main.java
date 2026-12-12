public class Main {
    public static void main(String[] args) { 

        Book mine = new Book("Mine", "Jay");
        Book yours = new Book("Yours", "Sam");
        System.out.println("Title: " + mine.getTitle());

        mine.describe();
        yours.describe();

        mine.giveBack();
        mine.borrow();
        mine.describe();

        mine.borrow();

        mine.giveBack();
        mine.describe();
    }
}