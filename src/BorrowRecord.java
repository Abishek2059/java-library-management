public class BorrowRecord {
    private int id;
    private int bookId;
    private int memberId;

    public BorrowRecord(int id, int bookId, int memberId) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
    }

    public int getId() { return id; }
    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }

    @Override
    public String toString() {
        return "BorrowRecord [ID=" + id + ", BookID=" + bookId + ", MemberID=" + memberId + "]";
    }
}
