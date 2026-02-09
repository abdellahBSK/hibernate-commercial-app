package dao;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import jakarta.persistence.*;

/**
 * ╔═══════════════════════════════════════════╗
 * ║     HIBERNATE UTILITY CLASS               ║
 * ║     Session Factory Configuration         ║
 * ║     Abdellah Bouskri - Software Engineer  ║
 * ╚═══════════════════════════════════════════╝
 */
public class HibernateUtil {
    
    private static final SessionFactory sessionFactory;
    
    // Static block to initialize SessionFactory
    static {
        try {
            // Create Configuration and load hibernate.cfg.xml from classpath
            Configuration config = new Configuration();
            sessionFactory = config.configure("hibernate.cfg.xml").buildSessionFactory();
            System.out.println("✅ Hibernate SessionFactory initialized successfully!");
        } 
        catch (HibernateException e) {
            System.err.println("❌ Error initializing Hibernate SessionFactory:");
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }
    
    /**
     * Get the Hibernate SessionFactory instance.
     * @return SessionFactory instance
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
    
    /**
     * Close the SessionFactory and release resources.
     */
    public static void shutdown() {
        try {
            if (sessionFactory != null) {
                sessionFactory.close();
                System.out.println("✅ Hibernate SessionFactory closed successfully!");
            }
        } 
        catch (HibernateException e) {
            System.err.println("❌ Error closing Hibernate SessionFactory:");
            e.printStackTrace();
        }
    }
    
    /**
     * Test Hibernate connectivity.
     */
    public static void main(String[] argv) {
        try {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session session = sf.openSession();
            System.out.println("✅ Database connection successful!");
            session.close();
        } 
        catch (Exception e) {
            System.err.println("❌ Database connection failed:");
            e.printStackTrace();
        }
    }
}
