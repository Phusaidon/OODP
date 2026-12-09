package workshop1;

class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return "Book: \"" + title + "\" by " + author + " (" + year + ")";
    }
}

public class Q11 {
    public static void main(String[] args) {
        Book book = new Book("One Piece", "Oda", 1979);
        System.out.println(book);
    }
}