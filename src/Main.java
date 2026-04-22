public class Main {
    public static void main(String[] args) {
        Library biblioteka = new Library();

        LibraryItem b1 = new Book("Harry Potter and The Prisoner of Azkaban", 2001, 430, "J.K. Rowling");
        LibraryItem b2 = new Book("Romeo and Juliet", 1960, 280, "William Shakespeare");
        LibraryItem m1 = new Magazine("New York Times", 2026, 20, 30);
        LibraryItem c1 = new ComicBook("The Amazing Spider-Man", 1985, 70, "Stan Lee");
        LibraryItem c2 = new ComicBook("Pokemon", 2013, 90, "Gi Han Jin");

        biblioteka.registerItem(b1);
        biblioteka.registerItem(b2);
        biblioteka.registerItem(m1);
        biblioteka.registerItem(c1);
        biblioteka.registerItem(c2);

        Member u1 = new Member("Miłosz Badylak", 20, true);
        Member u2 = new Member("Robert Kubica", 47, true);
        Member u3 = new Member("Adam Nowak", 60, false);

        biblioteka.registerMember(u1);
        biblioteka.registerMember(u2);
        biblioteka.registerMember(u3);

        try {
            biblioteka.addLoan(b1, u1, 7);
            biblioteka.addLoan(b2, u2, 5);
            biblioteka.addLoan(c1, u1, 10);

            biblioteka.addLoan(b1, u2, 3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            biblioteka.addLoan(m1, u3, 4);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        biblioteka.returnItem(b1);

        try {
            biblioteka.addLoan(b1, u2, 3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        biblioteka.printStatistics();
    }


}