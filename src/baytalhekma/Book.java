package baytalhekma;

public class Book extends LibraryItem{

    private final String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "Book", 0.50);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getExtraDetail(){
        return "Author: " + getAuthor();
    }
}