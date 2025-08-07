import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Management ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Add Borrow Record");
            System.out.println("4. Update Book");
            System.out.println("5. Update Member");
            System.out.println("6. Update Borrow Record");
            System.out.println("7. Delete Book");
            System.out.println("8. Delete Member");
            System.out.println("9. Delete Borrow Record");
            System.out.println("10. List Books");
            System.out.println("11. List Members");
            System.out.println("12. List Borrow Records");
            System.out.println("13. Exit");
            System.out.println();

            System.out.print("Choose option: ");
           
            int choice = sc.nextInt();
            System.err.println();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Title: ");
                        sc.nextLine(); // consume newline
                        String title = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        system.addBook(title, author);
                        break;
                    case 2:
                        System.out.print("Name: ");
                        sc.nextLine(); // consume newline
                        String name = sc.nextLine();
                        system.addMember(name);
                        break;
                    case 3:
                        System.out.print("Book ID: ");
                        int bookId = sc.nextInt();
                        System.out.print("Member ID: ");
                        int memberId = sc.nextInt();
                        system.addBorrowRecord(bookId, memberId);
                        break;
                    case 4:
                        System.out.print("Book ID to Update: ");
                        int updateBookId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Title: ");
                        String newTitle = sc.nextLine();
                        System.out.print("New Author: ");
                        String newAuthor = sc.nextLine();
                        system.updateBook(updateBookId, newTitle, newAuthor);
                        break;
                    case 5:
                        System.out.print("Member ID to Update: ");
                        int updateMemberId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        system.updateMember(updateMemberId, newName);
                        break;
                    case 6:
                        System.out.print("Borrow Record ID to Update: ");
                        int updateBorrowId = sc.nextInt();
                        System.out.print("New Book ID: ");
                        int newBookId = sc.nextInt();
                        System.out.print("New Member ID: ");
                        int newMemberId = sc.nextInt();
                        system.updateBorrowRecord(updateBorrowId, newBookId, newMemberId);
                        break;
                    case 7:
                        System.out.print("Book ID to Delete: ");
                        int delBookId = sc.nextInt();
                        system.deleteBook(delBookId);
                        break;
                    case 8:
                        System.out.print("Member ID to Delete: ");
                        int delMemberId = sc.nextInt();
                        system.deleteMember(delMemberId);
                        break;
                    case 9:
                        System.out.print("Borrow Record ID to Delete: ");
                        int delBorrowId = sc.nextInt();
                        system.deleteBorrowRecord(delBorrowId);
                        break;
                    case 10:
                        system.listBooks();
                        break;
                    case 11:
                        system.listMembers();
                        break;
                    case 12:
                        system.listBorrowRecords();
                        break;
                    case 13:
                        System.out.println("Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); // reset scanner
            }
        }
    }
}
