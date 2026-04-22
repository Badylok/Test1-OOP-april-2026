public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int year, int pages, int issueNumber) {
        super(title, year, pages);
        if (issueNumber <= 0) throw new IllegalArgumentException();
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString() {
        return super.toString() + " Issue: " + issueNumber;
    }
}