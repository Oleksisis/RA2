package dam.m6.uf2;

import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class PreguntaHibernatePgDAO {

    private final SessionFactory sessionFactory;

    public PreguntaHibernatePgDAO(SessionFactory sessionFactory) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        this.sessionFactory = sessionFactory;
    }

    public List<Pregunta> getAll() {
        try (Session session = sessionFactory.openSession()){
            Query<Pregunta> query = session.createQuery("FROM Pregunta", Pregunta.class);
            return query.list();
        } catch (Exception e) {
            System.out.println("Error Obtenint les preguntes (Hibernate)"+e.getMessage());
            return Collections.emptyList();
        }   
        //return query1.getResultList(); // retorna la llista de preguntes obtinguda de la base de dades
    }

    public void add(Pregunta pregunta) {
        if (pregunta == null){
            return;
        }
        
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()){
            transaction = session.beginTransaction();
            session.persist(pregunta);
            transaction.commit();
            System.out.println("Pregunta afegida correctament (Hibernate).");
        } catch (Exception e){
            if(transaction != null && transaction.getStatus().canRollback()){
                transaction.rollback();
            }
            System.out.println("Error afegint la pregunta (Hibernate) "+e.getMessage());
        }
    }


    public List<Pregunta> getByText(String text) {
        try (Session session = sessionFactory.openSession()) {
            Query<Pregunta> query = session.createQuery(
                    "FROM Pregunta WHERE pregunta LIKE :text",
                    Pregunta.class);
            query.setParameter("text", "%" + text + "%");
            return query.getResultList();

        }
    }
}
