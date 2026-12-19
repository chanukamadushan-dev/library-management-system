package controllers.dashboard;

import db.DBConnection;
import entity.MemberEntity;
import hibernate.db;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.IssueDto;
import org.hibernate.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MainDashboardController {

    private static MainDashboardController instance;

    Connection connection = DBConnection.getInstance().getConnection();

    public MainDashboardController() {
    }

    public Long bookCount(){

        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "select SUM (b.quantity) from BookEntity b";
        Long bookCount= session.createQuery(hql, Long.class).getSingleResult();
        System.out.println(bookCount);
        return bookCount;
    }

    public Long memberCount(){
        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "select Count (m.id) from MemberEntity m";
        Long membetCount= session.createQuery(hql, Long.class).getSingleResult();

        return membetCount;
    }

    public int getBorrowedBookCount() {

        String SQL = "select count(bw.borrowing_id)\n" +
                "from borrwings bw;";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return resultSet.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;

    }

    public int getOverdueBookCount() {

        String SQL = "select count(borrowing_id)\n" +
                "from borrwings\n" +
                "where current_date>due_date;";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                return resultSet.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;

    }

    public ObservableList<IssueDto> getTableData() {

        ObservableList<IssueDto> tableList = FXCollections.observableArrayList();

        String SQL = "select b. book_title, p.full_name, bw.borrow_date, bw.due_date\n" +
                "from borrwings bw\n" +
                "join books b on bw.book_id = b.isbn\n" +
                "join patrons p on bw.member_id = p.member_id;";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                IssueDto issue = new IssueDto(
                        resultSet.getString("b.book_title"),
                        resultSet.getString("p.full_name"),
                        resultSet.getDate("bw.borrow_date").toLocalDate(),
                        resultSet.getDate("bw.due_date").toLocalDate()
                );
                tableList.add(issue);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return tableList;
    }

    public static MainDashboardController getInstance() {
        if (instance == null) {
            instance = new MainDashboardController();
        }
        return instance;
    }
}
