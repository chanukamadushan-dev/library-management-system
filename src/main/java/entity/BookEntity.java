package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "book")
public class BookEntity {

    @Id
    @Column(name = "isbn")
    private String bookId;
    private String bookName;
    private String author;
    private String category;
    private String year;
    private Integer quantity;


    public BookEntity(){}
    public BookEntity(String bookId, String bookName, String author, String category, String year, Integer quantity) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.year = year;
        this.quantity = quantity;
    }

    public BookEntity(String bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
    }

    public String getIsbn() {
        return bookId;
    }

    public void setIsbn(String bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return bookId +" - "+bookName;
    }
}
