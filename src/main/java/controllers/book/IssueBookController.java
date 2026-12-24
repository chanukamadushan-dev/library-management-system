package controllers.book;

import controllers.member.ManageMemberController;
import db.DBConnection;
import entity.BookEntity;
import entity.IssueBookEntity;
import entity.MemberEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.BookDto;
import hibernate.db;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.sql.*;
//import java.util.Date;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class IssueBookController {

    Connection connection = DBConnection.getInstance().getConnection();

    private static IssueBookController instance;


    public IssueBookController() {
    }


    public List<MemberEntity> getMemberIdAndName() {

        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "from MemberEntity";
        List<MemberEntity> memberEntityList = session.createQuery(hql, MemberEntity.class).getResultList();

        return memberEntityList;
    }

    public List<BookEntity> getBookIdAndName() {

        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "from BookEntity";
        List<BookEntity> bookEntityList = session.createQuery(hql, BookEntity.class).getResultList();

        return bookEntityList;
    }

    public void IssueBook(
            String memberId,
            String bookId,
            LocalDate issueDate,
            LocalDate dueDate
    ) {

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        IssueBookEntity issueBookEntity = new IssueBookEntity(
                memberId,
                bookId,
                issueDate,
                dueDate
        );
        session.persist(issueBookEntity);
        transaction.commit();
    }


//    public void IssueBook(
//
//            String bookId,
//            String memberId,
//            LocalDate borrowDate,
//            LocalDate dueDate
//
//    ){
//        String SQL = "INSERT INTO borrwings(book_id, member_id, borrow_date, due_date) " +
//                     "VALUES (?, ?, ?, ?)";
//
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
//            preparedStatement.setString(1,bookId);
//            preparedStatement.setString(2,memberId);
//            preparedStatement.setDate(3, Date.valueOf(borrowDate));
//            preparedStatement.setDate(4, Date.valueOf(dueDate));
//            preparedStatement.executeUpdate();
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//    }

    public static IssueBookController getInstance() {
        if (instance == null) {
            instance = new IssueBookController();
        }
        return instance;
    }
}
