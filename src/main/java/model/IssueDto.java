package model;

import java.time.LocalDate;

public class IssueDto {
    private int borrowId;
    private String memberId;
    private String bookTitle;
    private String memberName;
    private MemberDto member;
    private BookDto book;
    private String bookId;

    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private String status;


    public IssueDto(MemberDto member, BookDto book, LocalDate issueDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.status = "Borrowed";
    }

    public IssueDto(String memberId, String bookTitle, LocalDate issueDate, LocalDate dueDate,
                    LocalDate returnDate) {
        this.memberId = memberId;
        this.bookTitle = bookTitle;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public IssueDto(String memberId, String bookTitle, LocalDate issueDate, LocalDate dueDate,
                    LocalDate returnDate, String status) {
        this.memberId = memberId;
        this.bookTitle = bookTitle;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public IssueDto(int borrowId, String bookTitle, String memberName, String memberId, LocalDate issueDate, LocalDate dueDate) {
        this.borrowId = borrowId;
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public IssueDto(int borrowId, String bookId) {
        this.borrowId = borrowId;
        this.bookId = bookId;
    }

    public IssueDto(String bookTitle, String memberName, LocalDate issueDate, LocalDate dueDate) {
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public MemberDto getMember() {
        return member;
    }

    public BookDto getBook() {
        return book;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getMemberName() {
        return memberName;
    }

    public int getBorrowId() {
        return borrowId;
    }

    public void setMember(MemberDto member) {
        this.member = member;
    }

    public void setBook(BookDto book) {
        this.book = book;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setBorrowId(int borrowId) {
        this.borrowId = borrowId;
    }

    @Override
    public String toString() {
        return borrowId+" - "+bookTitle;
    }
}
