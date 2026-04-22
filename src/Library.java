import java.util.*;

public class Library {
    private List<LibraryItem> items = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public void registerItem(LibraryItem item) {
        items.add(item);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void addLoan(LibraryItem item, Member member, int days)
            throws ItemUnavailableException, InactiveMemberException, ItemAlreadyLoanedException {

        if (!item.isAvailable())
            throw new ItemUnavailableException("Item '" + item.getTitle() + "' is already loaned.");

        if (!member.isActive())
            throw new InactiveMemberException("Member '" + member.getFullName() + "' is inactive.");

        for (Loan l : loans) {
            if (l.getItem().equals(item))
                throw new ItemAlreadyLoanedException("Already loaned");
        }

        Loan loan = new Loan(item, member, days);
        loans.add(loan);
        item.setAvailable(false);

        printLoans();
    }

    public void returnItem(LibraryItem item) {
        for (Loan loan : loans) {
            if (loan.getItem().equals(item)) {
                item.setAvailable(true);
                loans.remove(loan);
                System.out.println("Item '" + item.getTitle() + "' returned.");
                return;
            }
        }

        throw new ItemNotLoanedException(
                "Item '" + item.getTitle() + "' is not currently loaned."
        );
    }



    private void printLoans() {
        for (Loan l : loans) {
            System.out.println(l);
        }
        System.out.println();
    }

    public void printStatistics() {
        Map<Member, Integer> count = new HashMap<>();

        for (Loan l : loans) {
            count.put(l.getMember(), count.getOrDefault(l.getMember(), 0) + 1);
        }

        members.stream()
                .sorted((a, b) -> count.getOrDefault(b, 0) - count.getOrDefault(a, 0))
                .forEach(m ->
                        System.out.println(m.getFullName() + ", Items loaned: " + count.getOrDefault(m, 0))
                );
    }
}