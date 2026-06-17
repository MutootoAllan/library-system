import java.util.List;

public class LibraryDemo {
  public static void main(String[] args) {
    // Create a library
    Library library = new Library();

    // Create books
    Book book1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
    Book book2 = new Book("978-0596009205", "Head First Java", "Kathy Sierra");
    Book book3 = new Book("978-1617291999", "Java 8 in Action", "Raoul-Gabriel Urma");

    // Add books to library
    library.addBook(book1);
    library.addBook(book2);
    library.addBook(book3);

    // Create members
    Member member1 = new Member("M001", "Alice");
    Member member2 = new Member("M002", "Bob");

    // Register members
    library.registerMember(member1);
    library.registerMember(member2);

    // Print initial state
    System.out.println("--- BEFORE ANY LOANS ---");
    library.printState();

    // Lend book1 to Alice
    System.out.println("--- LENDING BOOK 1 TO ALICE ---");
    library.lendBook("978-0134685991", "M001");
    library.printState();

    // Try to lend the same book again (should be rejected)
    System.out.println("--- TRY TO LEND BOOK 1 TO BOB (should fail) ---");
    library.lendBook("978-0134685991", "M002");
    library.printState();

    // Lend book2 to Bob
    System.out.println("--- LENDING BOOK 2 TO BOB ---");
    library.lendBook("978-0596009205", "M002");
    library.printState();

    // Return book1
    System.out.println("--- RETURN BOOK 1 ---");
    library.returnBook("978-0134685991");
    library.printState();

    System.out.println("--- TRY TO RETURN BOOK 3 (not on loan) ---");
    library.returnBook("978-1617291999");
    library.printState();
  }
}