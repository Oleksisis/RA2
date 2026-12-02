package dam.castellet2627;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;


public class EsportHibernatePgDAO {

    private final SessionFactory sessionFactory;

    public EsportHibernatePgDAO(SessionFactory sessionFactory) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        this.sessionFactory = sessionFactory;
    }

    // Guardar un usuari
    public void add(Esport esport) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.save(esport);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // Obtenir tots els usuaris
    public List<Esport> getAll() {
        try (Session session = sessionFactory.openSession()) {
            Query<Esport> query = session.createQuery("FROM User", Esport.class);
            return query.getResultList();
        }
    }

    // Buscar usuaris per nom
    public List<Esport> getByName(String name) {
        try (Session session = sessionFactory.openSession()) {
            Query<Esport> query = session.createQuery("FROM User WHERE name LIKE :name", Esport.class);
            query.setParameter("name", "%" + name + "%");
            return query.getResultList();
        }
    }
}