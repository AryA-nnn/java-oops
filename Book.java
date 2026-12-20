public class Book implements Summarizable {
    private String title;
    private String author;
    private boolean available = true;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    @Override
    public String summary() {
        String status;
        if (available) {
            status = "available";
        } else {
            status ="unavailable";
        }
        return "The Book " + title + " of " + author + " is " + status;
    }

    public void borrow() {
        if (available) {
            available = false;
            System.out.println("Thank You for borrowing " + title);
        } else {
            System.out.println(title + " is already borrowed");
        }
    }

    public void giveBack() {
        if (!available) {
            available = true;
            System.out.println("Thank You for returning " + title);
        } else {
            System.out.println("The book " + title + " was never borrowed");
        }
    }

    public void describe() {
       System.out.println(summary());
    }
}
