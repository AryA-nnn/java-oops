public class Book {
    private String title;
    private String author;
    private boolean available = true;

    public Book(String title, String author){
        this.title = title;
        this.author = author;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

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
            System.out.println("Thank You for returning " + title);
        } else {
            System.out.println("The book " + title + " was never borrowed");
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


