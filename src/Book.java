public class Book extends LibraryItem {
    private String author;

    public Book(String title, int year, int pages, String author) {
        super(title, year, pages);
        if (author == null || author.isEmpty()) throw new IllegalArgumentException();
        this.author = author;
    }

    @Override
    public String toString() {
        return super.toString() + " Author: " + author;
    }
}