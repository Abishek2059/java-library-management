import java.util.*;

public class LibrarySystem {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<BorrowRecord> borrowRecords = new ArrayList<>();

    private int bookIdCounter = 1;
    private int memberIdCounter = 1;
    private int borrowIdCounter = 1;

    // Create
    public void addBook(String title, String author) {
        Book newBook = new Book(bookIdCounter++, title, author);
        books.add(newBook);
        System.out.println();
        System.out.println("Book added: ID = " + newBook.getId() + ", Title = " + newBook.getTitle() + ", Author = "+ newBook.getAuthor());
    }
    

    public void addMember(String name) {
        Member newMember = new Member(memberIdCounter++, name);
        members.add(newMember);
        System.out.println("New Member added: ID = " + newMember.getId() + ", Name = " + newMember.getName());
    }
    

    public void addBorrowRecord(int bookId, int memberId) {
        Book book = books.stream()
                         .filter(b -> b.getId() == bookId)
                         .findFirst()
                         .orElseThrow(() -> new RuntimeException("Book not found"));
                         
        Member member = members.stream()
                               .filter(m -> m.getId() == memberId)
                               .findFirst()
                               .orElseThrow(() -> new RuntimeException("Member not found"));
    
        BorrowRecord newBorrow = new BorrowRecord(borrowIdCounter++, bookId, memberId);
        borrowRecords.add(newBorrow);
    
        System.out.println("Borrow record added: " + member.getName() + " has borrowed '" + book.getTitle() + "'.");
    }
    

    // Update
    public void updateBook(int id, String newTitle, String newAuthor) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newTitle);
                b.setAuthor(newAuthor);
                System.out.println("Book updated.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void updateMember(int id, String newName) {
        for (Member m : members) {
            if (m.getId() == id) {
                m.setName(newName);
                System.out.println("Member updated.");
                return;
            }
        }
        System.out.println("Member not found.");
    }

    public void updateBorrowRecord(int id, int newBookId, int newMemberId) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getId() == id) {
                borrowRecords.remove(br);
                borrowRecords.add(new BorrowRecord(id, newBookId, newMemberId));
                System.out.println("Borrow record updated.");
                return;
            }
        }
        System.out.println("Borrow record not found.");
    }

    // Delete
    public void deleteBook(int id) {
        boolean isBorrowed = borrowRecords.stream().anyMatch(br -> br.getBookId() == id);
        if (isBorrowed) {
            System.out.println("Cannot delete book; it is associated with a borrow record.");
            return;
        }
        books.removeIf(b -> b.getId() == id);
        System.out.println("Book deleted.");
    }

    public void deleteMember(int id) {
        boolean hasBorrow = borrowRecords.stream().anyMatch(br -> br.getMemberId() == id);
        if (hasBorrow) {
            System.out.println("Cannot delete member; they are associated with a borrow record.");
            return;
        }
        members.removeIf(m -> m.getId() == id);
        System.out.println("Member deleted.");
    }

    public void deleteBorrowRecord(int id) {
        borrowRecords.removeIf(br -> br.getId() == id);
        System.out.println("Borrow record deleted.");
    }

    // Display
    public void listBooks() {
        System.out.println("--- Book List ---");
        books.forEach(System.out::println);
    }

    public void listMembers() {
        System.out.println("--- Member List ---");
        members.forEach(System.out::println);
    }

    public void listBorrowRecords() {
        System.out.println("--- Borrow Records ---");
        for (BorrowRecord br : borrowRecords) {
            // Find the member
            Member member = members.stream()
                                   .filter(m -> m.getId() == br.getMemberId())
                                   .findFirst()
                                   .orElse(null);
    
            // Find the book
            Book book = books.stream()
                             .filter(b -> b.getId() == br.getBookId())
                             .findFirst()
                             .orElse(null);
    
            if (member != null && book != null) {
                System.out.println("BorrowRecord [ID=" + br.getId() + 
                                   ", Book: " + book.getTitle() +
                                   ", Member: " + member.getName() + 
                                   " (ID=" + member.getId() + ")]");
            } else {
                System.out.println("BorrowRecord [ID=" + br.getId() + "] (Invalid Data)");
            }
        }
    }
    
}
