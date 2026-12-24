package controllers.member;

import db.DBConnection;
import entity.MemberEntity;
import hibernate.db;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.MemberDto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.lang.reflect.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.util.List;

public class ManageMemberController {
    private static ManageMemberController instance;

    private ManageMemberController() {
    }

    Connection connection = DBConnection.getInstance().getConnection();

    private void ManageMemberController() {
    }

    public void addMember(MemberEntity memberEntity) {

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(memberEntity);
        transaction.commit();
    }

    public List<MemberEntity> getAllMembers(){

        Session session = db.getInstance().getSessionFactory().openSession();
        String hql = "from MemberEntity";
        List<MemberEntity> memberEntityList = session.createQuery(hql, MemberEntity.class).getResultList();

        return memberEntityList;
    }

//    public ObservableList<MemberDto> getAllMembers() {
//
//        ObservableList<MemberDto> memberList = FXCollections.observableArrayList();
//
//        String SQL = "SELECT member_id, full_name, email, contact, adress FROM patrons";
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            while (resultSet.next()) {
//
//                MemberDto member = new MemberDto(
//                        resultSet.getString("member_id"),
//                        resultSet.getString("full_name"),
//                        resultSet.getString("email"),
//                        resultSet.getString("contact"),
//                        resultSet.getString("adress")
//                );
//
//                memberList.add(member);
//            }
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return memberList;
//    }

    public MemberEntity searchMember(String id) {

        Session session = db.getInstance().getSessionFactory().openSession();

        MemberEntity member = session.find(MemberEntity.class, id);

        session.close();

        return member;
    }

    public void updateMember(
            String id,
            String name,
            String email,
            String phone,
            String address

    ) {

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        String updateSql = "Update MemberEntity set name = ?1, email = ?2, phone = ?3, address = ?4 where id = ?5";
//        int updatedQ = session.createQuery(updateSql)
//                .setParameter(1, name)
//                .setParameter(2, email)
//                .setParameter(3, phone)
//                .setParameter(4, address)
//                .setParameter(5, id)
//                .executeUpdate();


        MemberEntity member = session.get(MemberEntity.class, id);
        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);
        member.setAddress(address);


        transaction.commit();
    }


    public void deleteMember(String id) {

        SessionFactory sessionFactory = db.getInstance().getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        MemberEntity member = session.get(MemberEntity.class, id);
        if (member != null){
            session.remove(member);
        }

        transaction.commit();
    }

    public static ManageMemberController getInstance() {
        if (instance == null) {
            instance = new ManageMemberController();
        }
        return instance;
    }
}
