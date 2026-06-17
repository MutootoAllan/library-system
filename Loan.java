import java.util.Date;

public class Loan {
  private Member member;
  private Book book;
  private Date borrowDate;
  private Date dueDate;

  public Loan(Member member, Book book, Date borrowDate, Date dueDate) {
    this.member = member;
    this.book = book;
    this.borrowDate = borrowDate;
    this.dueDate = dueDate;
  }

  public Member getMember() {
    return member;
  }

  public Book getBook() {
    return book;
  }

  public Date getBorrowDate() {
    return borrowDate;
  }

  public Date getDueDate() {
    return dueDate;
  }

  @Override
  public String toString() {
    return "Loan{" +
        "member=" + member.getName() +
        ", book=" + book.getTitle() +
        ", borrowDate=" + borrowDate +
        ", dueDate=" + dueDate +
        '}';
  }
}