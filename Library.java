import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class Library {
  private List<Book> books;
  private List<Member> members;
  private List<Loan> loans;

  public Library() {
    books = new ArrayList<>();
    members = new ArrayList<>();
    loans = new ArrayList<>();
  }

  // we adding a book
  public void addBook(Book book) {
    books.add(book);
  }

  // Registering a member
  public void registerMember(Member member) {
    members.add(member);
  }

  // Search for a book by title
  public List<Book> searchByTitle(String title) {
    List<Book> result = new ArrayList<>();
    for (Book b : books) {
      if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
        result.add(b);
      }
    }
    return result;
  }

  // Lend a book to a member
  public boolean lendBook(String isbn, String memberId) {
    // Find the book
    Book bookToLend = null;
    for (Book b : books) {
      if (b.getIsbn().equals(isbn)) {
        bookToLend = b;
        break;
      }
    }
    if (bookToLend == null) {
      System.out.println("Book not found.");
      return false;
    }

    // Check if book is available
    if (!bookToLend.isAvailable()) {
      System.out.println("Book is already on loan.");
      return false;
    }

    // Fnd the member
    Member member = null;
    for (Member m : members) {
      if (m.getMemberId().equals(memberId)) {
        member = m;
        break;
      }
    }
    if (member == null) {
      System.out.println("Member not found.");
      return false;
    }

    // lon dates
    Date borrowDate = new Date();
    Calendar cal = Calendar.getInstance();
    cal.setTime(borrowDate);
    cal.add(Calendar.DAY_OF_MONTH, 14);
    Date dueDate = cal.getTime();

    // Create Loan object
    Loan loan = new Loan(member, bookToLend, borrowDate, dueDate);

    // book status
    bookToLend.setAvailable(false);

    // Add loan to member's list and library's list
    member.addLoan(loan);
    loans.add(loan);

    System.out.println("Book lent successfully.");
    return true;
  }

  // Return a book
  public boolean returnBook(String isbn) {
    // Find the active loan for this book
    Loan loanToRemove = null;
    for (Loan l : loans) {
      if (l.getBook().getIsbn().equals(isbn)) {
        loanToRemove = l;
        break;
      }
    }

    if (loanToRemove == null) {
      System.out.println("No active loan found for this book.");
      return false;
    }

    Book book = loanToRemove.getBook();
    book.setAvailable(true);

    Member member = loanToRemove.getMember();
    member.removeLoan(loanToRemove);

    // Remove loan from lbrry's list
    loans.remove(loanToRemove);

    System.out.println("Book returned successfully.");
    return true;
  }

  public void printState() {
    System.out.println("\n=== LIBRARY STATE ===");
    System.out.println("Books:");
    for (Book b : books) {
      System.out.println("  " + b);
    }
    System.out.println("\nMembers:");
    for (Member m : members) {
      System.out.println("  " + m);
    }
    System.out.println("\nActive Loans:");
    for (Loan l : loans) {
      System.out.println("  " + l);
    }
    System.out.println("=====================\n");
  }
}