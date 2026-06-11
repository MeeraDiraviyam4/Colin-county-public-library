public class Book {
    private String title;
    private String author;
    private int id;

    public Book(String title, String author, int id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    // getter method for author
    public String getAuthor() {
        return author;
    }

    // getter method for id
    public int getId() {
        return id;
    }
}