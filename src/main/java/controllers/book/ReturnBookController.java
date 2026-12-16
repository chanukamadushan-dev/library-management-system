package controllers.book;

import db.DBConnection;
import entity.IssueBookEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.IssueDto;
import org.hibernate.Session;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;
import hibernate.db;
public class ReturnBookController {
    Connection connection = DBConnection.getInstance().getConnection();

    public ObservableList<IssueDto> getBorrowBook() {

        ObservableList<IssueDto> issueList = FXCollections.observableArrayList();
        String SQL = "SELECT borrowing_id, book_id FROM borrwings";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {

                IssueDto issue = new IssueDto(
                        resultSet.getInt("borrowing_id"),
                        resultSet.getString("book_id")
                );
                issueList.add(issue);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return issueList;
    }

    public List<IssueDto> getBorrowData() {

        try (Session session = db.getInstance()
                .getSessionFactory().openSession()) {

            String hql = "";

            List<IssueDto> list = session
                    .createQuery(hql, IssueDto.class)
                    .getResultList();

            System.out.println("Book JOIN Records: " + list.size());

            for (IssueDto dto : list) {
                System.out.println(dto);
            }

            return list;
        }
    }
//    public List<IssueDto> getBorrowData() {
//
//        try (Session session = db.getInstance().getSessionFactory().openSession()) {
//
//            String hql = "SELECT new model.IssueDto(i.borrowId, b.bookName) " +
//                    "FROM IssueBookEntity i " +
//                    "JOIN BookEntity b ON i.bookId = b.isbn " +
//                    "WHERE i.returnDate IS NULL";
//
//            List<IssueDto> list = session
//                    .createQuery(hql, IssueDto.class)
//                    .getResultList();
//
//            System.out.println("Records: " + list.size());
//
//            return null;
//        }
//
//    }

//    public ObservableList<IssueDto> getBorrowData() {
//        ObservableList<IssueDto> borrowList = FXCollections.observableArrayList();
//
//        String SQL = "select bw.borrowing_id, p.member_id, b.book_title, p.full_name, bw.borrow_date, bw.due_date\n" +
//                "from borrwings bw\n" +
//                "join books b\n" +
//                "on b.ISBN = bw.book_id\n" +
//                "join patrons p\n" +
//                "on p.member_id = bw.member_id " +
//                "WHERE bw.return_date IS NULL;";
//
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            while (resultSet.next()) {
//
//                IssueDto issue = new IssueDto(
//                        resultSet.getInt("bw.borrowing_id"),
//                        resultSet.getString("b.book_title"),
//                        resultSet.getString("p.member_id"),
//                        resultSet.getString("p.full_name"),
//                        resultSet.getDate("bw.borrow_date").toLocalDate(),
//                        resultSet.getDate("bw.due_date").toLocalDate()
//                        );
//                borrowList.add(issue);
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//        return borrowList;
//    }

    public void setDate(
            int borrowId,
            LocalDate returnDate
    ) {
        String SQL = "UPDATE borrwings SET return_date = ? WHERE borrowing_id = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);

            preparedStatement.setDate(1, Date.valueOf(returnDate));
            preparedStatement.setInt(2,borrowId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
