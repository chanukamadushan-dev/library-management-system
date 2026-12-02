package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class BookData {

    private static ObservableList<BookDto> bookList = FXCollections.observableArrayList();

    public static void addBook(BookDto book) {
        bookList.add(book);
    }

    public static ObservableList<BookDto> getBookList(){
        return bookList;
    }
}
