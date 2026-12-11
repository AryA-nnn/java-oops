public class Book {
    String title;
    String author;
    boolean available = true;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    public void borrow(){
        if (available){
            available = false;
            System.out.println("Thank You for borrowing " + title);
        } else {
            System.out.println(title + " is already borrowed");
        }
    }

    public void giveBack(){
        if (!available){
            available = true;
            System.out.println("Thank You for returning the book ");
        } else {
            System.out.println("The book was never borrowed");
        }
    }

    public void describe(){
        if(available){
            System.out.println("The Book " + title + " of " + author + " is available." );
        } else {
           System.out.println("The Book " + title + " of " + author + " is unavailable." ); 
        }
    }
}


