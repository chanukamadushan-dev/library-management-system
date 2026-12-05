package controllers.book;

import db.DBConnection;
import entity.BookEntity;
import hibernate.db;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.BookDto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.sql.*;

public class AddBookController {

    private static AddBookController instance;

    private AddBookController(){}


    Connection connection = DBConnection.getInstance().getConnection();

    public void addBook(BookEntity entity){

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(entity);
        transaction.commit();
    }

//    public void addBook(
//         String isbn,
//         String bookTitle,
//         String author,
//         String category,
//         int publishYear,
//         int quantity
//    ){
//
//        String SQL = "INSERT INTO books VALUES " +
//                            "(?, ?, ?, ?, ?, ?)";
//
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
//            preparedStatement.setString(1, isbn);
//            preparedStatement.setString(2, bookTitle);
//            preparedStatement.setString(3, author);
//            preparedStatement.setString(4, category);
//            preparedStatement.setInt(5, publishYear);
//            preparedStatement.setInt(6, quantity);
//
//            preparedStatement.executeUpdate();
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }

    public ObservableList<BookDto> getAllBooks(){
        ObservableList<BookDto> bookList = FXCollections.observableArrayList();

        String SQL = "SELECT ISBN, book_title, author, category, publish_year, quantity FROM books ";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                BookDto book = new BookDto(
                        resultSet.getString("ISBN"),
                        resultSet.getString("book_title"),
                        resultSet.getString("author"),
                        resultSet.getString("category"),
                        resultSet.getString("publish_year"),
                        resultSet.getString("quantity")

                );
                bookList.add(book);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return bookList;
    }

    public static AddBookController getInstance(){
        if(instance == null){
            instance = new AddBookController();
        }
        return instance;
    }

}
