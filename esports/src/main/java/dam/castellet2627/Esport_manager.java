package dam.castellet2627;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import dam.castellet2627.view.View;



public class Esport_manager {

    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
        Scanner scanner = new Scanner(System.in);
        View view = new View();

        int opcio = 0;

        try {
            do {
                System.out.println("\n===== GESTIÓ D'ESPORTS I ATLETES (HIBERNATE) =====");
                System.out.println("1. Afegir un esport");
                System.out.println("2. Afegir un atleta");
                System.out.println("3. Llistar tots els esports");
                System.out.println("4. Llistar atletes per esport");
                System.out.println("5. Sortir");
                System.out.print("Tria una opció: ");

                try {
                    opcio = Integer.parseInt(scanner.nextLine());

                    switch (opcio) {
                        case 1 -> {
                            Esport nouEsport = view.EsportForm();
                            Transaction tx = null;
                            try (Session session = sessionFactory.openSession()) {
                                tx = session.beginTransaction();
                                session.persist(nouEsport);
                                tx.commit();
                                System.out.println("Esport afegit correctament!");
                            } catch (Exception e) {
                                if (tx != null) tx.rollback();
                                System.err.println("Error al afegir l'esport: " + e.getMessage());
                            }
                        }

                        case 2 -> {
                            try (Session session = sessionFactory.openSession()) {
                                List<Esport> esports = session.createQuery("FROM Esport ORDER BY id", Esport.class).list();
                                view.LlistaEsports(esports);

                                Atleta nouAtleta = view.AtletaForm();
                                Esport esportRef = session.getReference(Esport.class, nouAtleta.getCodDeporte());
                                nouAtleta.setEsport(esportRef);

                                Transaction tx = session.beginTransaction();
                                session.persist(nouAtleta);
                                tx.commit();
                                System.out.println("Atleta afegit correctament!");
                            } catch (Exception e) {
                                System.err.println("Error al afegir l'atleta: " + e.getMessage());
                            }
                        }

                        case 3 -> {
                            try (Session session = sessionFactory.openSession()) {
                                List<Esport> esports = session.createQuery("FROM Esport ORDER BY id", Esport.class).list();
                                view.LlistaEsports(esports);
                            }
                        }

                        case 4 -> {
                            try (Session session = sessionFactory.openSession()) {
                                List<Esport> esports = session.createQuery("FROM Esport ORDER BY id", Esport.class).list();
                                view.LlistaEsports(esports);

                                int esportId = view.DemanaEsport();
                                List<Atleta> atletes = session.createQuery(
                                                "FROM Atleta a WHERE a.esport.id = :idEsport ORDER BY a.id", Atleta.class)
                                        .setParameter("idEsport", esportId)
                                        .list();
                                view.LlistaAtletes(atletes);
                            }
                        }

                        case 5 -> System.out.println("Fins a reveure!");

                        default -> System.out.println("Opció no vàlida. Torna a provar.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Has d'introduir un número vàlid.");
                }

            } while (opcio != 5);
        } finally {
            sessionFactory.close();
            scanner.close();
        }
    }
}