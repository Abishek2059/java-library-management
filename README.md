# 📚 Library Management System (Java Console Application)

This is a **Java-based console application** for managing a small library. The system supports basic operations like managing books, members, and borrow records. It features CRUD operations (Create, Read, Update, Delete) and is built using simple object-oriented design.

---

## 🧩 Features

- Add, update, and delete books.
- Add, update, and delete library members.
- Track borrowing records between books and members.
- List all books, members, and borrow records.
- Interactive menu-driven interface using console input.

---

## 🛠️ Technologies Used

- Java 8 or higher
- Console I/O (`Scanner`)
- Object-Oriented Programming (OOP)

---

## 📁 Project Structure

```
LibrarySystem/
│
├── Main.java              # Main menu + user interface
├── Book.java              # Book class with ID, title, author
├── Member.java            # Member class with ID, name (not shown here)
├── BorrowRecord.java      # Record of who borrowed what (not shown here)
└── LibrarySystem.java     # Core logic (add/update/delete/list methods)
```

> Note: Only `Main.java` and `Book.java` were shown. Make sure to include `Member`, `BorrowRecord`, and `LibrarySystem` class files.

---

## 🚀 How to Run

1. **Clone the repo or copy the files.**

2. **Compile the files:**
   ```bash
   javac *.java
   ```

3. **Run the program:**
   ```bash
   java Main
   ```

4. **Follow the on-screen menu to perform operations.**

---

## 📷 Sample Menu

```
--- Library Management ---
1. Add Book
2. Add Member
3. Add Borrow Record
4. Update Book
5. Update Member
6. Update Borrow Record
7. Delete Book
8. Delete Member
9. Delete Borrow Record
10. List Books
11. List Members
12. List Borrow Records
13. Exit
Choose option: _
```

---

## 📌 Notes

- The system uses in-memory storage (no database).
- Each item (book, member, borrow record) is assigned a unique ID.
- You can extend the system to support file or database persistence.
