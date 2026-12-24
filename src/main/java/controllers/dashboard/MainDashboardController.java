package controllers.dashboard;

import db.DBConnection;
import hibernate.db;
import model.IssueDto;
import org.hibernate.Session;

import java.sql.Connection;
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
        return bookCount;
    }

    public Long memberCount(){
        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "select Count (m.id) from MemberEntity m";
        Long membetCount= session.createQuery(hql, Long.class).getSingleResult();

        return membetCount;
    }

    public Long borrowedBookCount(){
        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "select Count (bw.borrowId) from IssueBookEntity bw where bw.returnDate is Null";
        Long borroweBookCount= session.createQuery(hql, Long.class).getSingleResult();

        return borroweBookCount;
    }

    public Long overDueBookCount(){
        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "select Count (bw.borrowId) from IssueBookEntity bw where bw.returnDate > bw.dueDate";
        Long borroweBookCount= session.createQuery(hql, Long.class).getSingleResult();

        return borroweBookCount;
    }

    public List<IssueDto> getTableData() {

        try (Session session = db.getInstance()
                .getSessionFactory().openSession()) {

            String hql = "select new model.IssueDto(b.bookName, m.name, bw.issueDate, bw.dueDate)\n" +
                    "from IssueBookEntity bw\n" +
                    "join BookEntity b\n" +
                    "on b.bookId = bw.bookId\n" +
                    "join MemberEntity m\n" +
                    "on m.id = bw.memberId";

            List<IssueDto> list = session
                    .createQuery(hql, IssueDto.class)
                    .getResultList();
            return list;
        }
    }

    public static MainDashboardController getInstance() {
        if (instance == null) {
            instance = new MainDashboardController();
        }
        return instance;
    }
}
