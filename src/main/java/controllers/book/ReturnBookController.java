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
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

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

            String hql = "select new model.IssueDto(bw.borrowId,  b.bookName, m.name, m.id, bw.issueDate, bw.dueDate)\n" +
                    "from IssueBookEntity bw\n" +
                    "join BookEntity b\n" +
                    "on b.bookId = bw.bookId\n" +
                    "join MemberEntity m\n" +
                    "on m.id = bw.memberId\n" +
                    "where bw.returnDate is Null";

            List<IssueDto> list = session
                    .createQuery(hql, IssueDto.class)
                    .getResultList();

//            System.out.println("Book JOIN Records: " + list.size());
//
//            for (IssueDto dto : list) {
//                System.out.println(dto);
//            }

            return list;
        }
    }

    public void setDate(
            int borrowId,
            LocalDate returnDate
    ) {

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        IssueBookEntity issueBookEntity = session.get(IssueBookEntity.class, borrowId);
        issueBookEntity.setReturnDate(returnDate);

        transaction.commit();
    }
}
