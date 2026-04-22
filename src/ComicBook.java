class ComicBook extends LibraryItem {
    private String illustrator;

    public ComicBook(String title, int year, int pages, String illustrator) {
        super(title, year, pages);
        if (illustrator == null || illustrator.isEmpty()) throw new IllegalArgumentException();
        this.illustrator = illustrator;
    }

    @Override
    public String toString() {
        return super.toString() + " Illustrator: " + illustrator;
    }
}