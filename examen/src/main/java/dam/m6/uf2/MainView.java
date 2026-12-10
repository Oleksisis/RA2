package dam.m6.uf2;

import java.util.List;
import java.util.Scanner;

public class MainView {
    private final Scanner scanner = new Scanner(System.in);

    /**
     * @return
     */
    public int mainMenu() {
        System.out.println("--------------------------------------------------------");
        System.out.println("Benvingut al programa de preguntes");
        System.out.println("1. Mostra preguntes (jdbc)\n2. Afegir pregunta (jdbc)\n3. Mostra preguntes (hibernate)\n4. Afegir pregunta (hibernate)\n\n0 Sortir --> conn.close()");
        System.out.print("\nSelecciona una opció: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public void showPreguntes(List<Pregunta> list) {
        // Llistat d'usuaris
        System.out.println("Llistat de preguntes");
        for (Pregunta pregunta : list) {
            System.out.println("--------------------------------------------------------");
            System.out.println(pregunta.getPregunta());
            System.out.println("   A " + pregunta.getOp1());
            System.out.println("   B " + pregunta.getOp2());
            System.out.println("   C " + pregunta.getOp3());
            System.out.println("   D " + pregunta.getOp4());
            System.out.println("--------------------------------------------------------");
        }
    }




    public int selectQuestion(String string) {
        // TODO Auto-generated method stub
        System.out.println("Indica la pregunta: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    public Pregunta showQuestionForm(){
        // Formulari usuari,
        System.out.println("Creació de pregunta:");
        System.out.println("Text pregunta: ");
        String pregunta = scanner.nextLine();
        System.out.println("Opció 1: ");
        String op1 = scanner.nextLine();
        System.out.println("Opció 2: ");

        String op2 = scanner.nextLine();
        System.out.println("Opció 3: ");

        String op3 = scanner.nextLine();
                System.out.println("Opció 4: ");

        String op4 = scanner.nextLine();
        int resposta=0;
        do{
            System.out.println("Resposta vàlida (1/2/3/4): ");
            resposta = Integer.parseInt(scanner.nextLine().trim());
            if(resposta >= 1 && resposta <= 4){
                return new Pregunta(pregunta, op1, op2, op3, op4, resposta);
            } else {
                System.out.println("Resposta invàlida. Torna-ho a intentar.");
            }
        } while(resposta < 1 || resposta > 4);  
        return new Pregunta(pregunta, op1, op2, op3, op4, resposta);
    }

    public void showError(String string) {
        System.out.println("ERROR: " + string);
    }

}
