import java.util.UUID;

public abstract class LibraryItem implements Borrowable {
    private UUID id;
    private String title;
    private int year;
    private int pages;
    private boolean available = true;

    public LibraryItem(String title, int year, int pages) {
        if (title == null || title.isEmpty() || year <= 0 || pages <= 0)
            throw new IllegalArgumentException();

        this.id = UUID.randomUUID();
        this.title = title;
        this.year = year;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    public UUID getId() {
        return id;
    }


    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}