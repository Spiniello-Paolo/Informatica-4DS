import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Menu m = new Menu(20);

        try {
            m.carica("src/mensa.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File non trovato, si parte con menu vuoto.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        m.aggiungi(new Piatto(5, "pizza"));
        m.aggiungi(new Piatto(3, "lasagna"));
        m.aggiungi(new Piatto(8, "verdure"));

        System.out.println(m.stampaTutti());

        Scanner sc = new Scanner(System.in);

        System.out.println("Cosa vuoi ordinare: ");
        String ordine = sc.nextLine();

        try {
            m.ordina(ordine);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(m.stampaTutti());

        try {
            m.salva("src/mensa.txt");

        } catch (IOException e) {
            System.out.println("File non trovato, si parte con menu vuoto." + e.getMessage());
        }
    }
}
