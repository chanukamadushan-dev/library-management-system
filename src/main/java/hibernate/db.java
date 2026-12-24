package hibernate;

import entity.BookEntity;
import entity.IssueBookEntity;
import entity.MemberEntity;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class db {

    private static Configuration configuration;
    private static db instace;
    private static SessionFactory sessionFactory;


    private db() {
        configuration = new Configuration().
                setProperty("hibernate.connection.url",
                        "jdbc:mysql://localhost:3306/library_system_hibernateDB?createDatabaseIfNotExist=true")
                .setProperty("hibernate.connection.username", "root")
                .setProperty("hibernate.connection.password", "2004")
                .setProperty("hibernate.hbm2ddl.auto", "update")
                .addAnnotatedClass(BookEntity.class)
                .addAnnotatedClass(MemberEntity.class)
                .addAnnotatedClass(IssueBookEntity.class);

        sessionFactory = configuration.buildSessionFactory();
    }



    public static db getInstance(){
        if(instace == null){
            instace = new db();
        }
        return instace;
    }

    public SessionFactory getSessionFactory(){
        return sessionFactory;
    }


}
