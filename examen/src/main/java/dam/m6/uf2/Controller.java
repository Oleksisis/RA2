package dam.m6.uf2;

//import java.lang.module.Configuration;
import java.sql.Connection;
import java.sql.SQLException;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Controller {
	Connection conn;
	SessionFactory sessionFactory;

	public static void main(String[] args) throws SQLException { 
		System.out.println("Current directory (aquí heu de posar el XML): " + System.getProperty("user.dir"));
		Controller controller = new Controller();
		controller.init();
	}

	private void init() throws SQLException {

		this.conn = ConnectionManager.getConnection("examen/database.xml");
		PreguntaPgDAO preguntaPgDAO = new PreguntaPgDAO(this.conn);

		this.sessionFactory = new Configuration()
				.configure("hibernate.cfg.xml")
				.addAnnotatedClass(Pregunta.class)
				.buildSessionFactory();
		PreguntaHibernatePgDAO preguntaHibernatePgDAO = new PreguntaHibernatePgDAO(this.sessionFactory);

		MainView mainView = new MainView();
			
		int option;
		do {
			option = mainView.mainMenu();
			switch (option) {
				case 1:
					mainView.showPreguntes(preguntaPgDAO.getAll());
					break;
				case 2:
					Pregunta newPregunta = mainView.showQuestionForm();
					if (newPregunta != null) {
						preguntaPgDAO.add(newPregunta);
					} else {
						mainView.showError("Error en crear la pregunta.");
					}
					break;
				case 3:
					mainView.showPreguntes(preguntaHibernatePgDAO.getAll());
					break;
				case 4:
					Pregunta newHibernatePregunta = mainView.showQuestionForm();
					if (newHibernatePregunta != null) {
						preguntaHibernatePgDAO.add(newHibernatePregunta);
					} else {
						mainView.showError("Error en crear la pregunta.");
					}
					break;
				case 0:
					break;
				default:
					mainView.showError("Opció no vàlida.");
					break;
			}
		} while (option != 0);

		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				mainView.showError("No s'ha pogut tancar la connexió: " + e.getMessage());
			}
		}
		if (sessionFactory != null) {
			sessionFactory.close();
		}
	}
}
