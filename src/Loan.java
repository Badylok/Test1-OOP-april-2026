import java.time.LocalDate;

public class Loan {
    private LibraryItem item;
    private Member member;
    private LocalDate date;
    private int days;

    public Loan(LibraryItem item, Member member, int days) {
        this.item = item;
        this.member = member;
        this.date = LocalDate.now();
        this.days = days;

        System.out.println("\'" + member.getFullName() + "\' borrowed \"" +
                item.getTitle() + "\" for " + days + " days");
    }

    public LibraryItem getItem() { return item; }
    public Member getMember() { return member; }
    public LocalDate getDate() { return date; }
    public int getDays() { return days; }


    @Override
    public String toString() {
        return item.getTitle() + ", " + member.getFullName() + ", " + date + ", " + days;
    }
}