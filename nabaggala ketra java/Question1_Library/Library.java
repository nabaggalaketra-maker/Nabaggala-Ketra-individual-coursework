import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }
    public void registerMember(Member member) { members.add(member); }

    public boolean lendBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null) {
            System.out.println("Book not found.");
            return false;
        }
        if (member == null) {
            System.out.println("Member not found.");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Rejected: the book is already on loan.");
            return false;
        }

        Loan loan = new Loan(member, book, LocalDate.now(), LocalDate.now().plusDays(14));
        member.addLoan(loan);
        book.setAvailable(false);
        System.out.println("Loan successful: " + loan);
        return true;
    }

    public boolean returnBook(String isbn) {
        for (Member member : members) {
            for (Loan loan : new ArrayList<>(member.getLoans())) {
                if (loan.getBook().getIsbn().equals(isbn)) {
                    loan.getBook().setAvailable(true);
                    member.removeLoan(loan);
                    System.out.println("Returned: " + loan.getBook().getTitle());
                    return true;
                }
            }
        }
        System.out.println("No active loan found for ISBN: " + isbn);
        return false;
    }

    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) return book;
        }
        return null;
    }

    private Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) return member;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Books:\n");
        for (Book book : books) sb.append("  ").append(book).append("\n");
        sb.append("Members:\n");
        for (Member member : members) sb.append("  ").append(member).append("\n");
        return sb.toString();
    }
}
