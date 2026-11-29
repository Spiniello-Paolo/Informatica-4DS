import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Tris gioco = new Tris();
        boolean partitaInCorso = true;

        System.out.println("--- BENVENUTO A TRIS ---");
        System.out.println("Inserisci le coordinate nel formato: riga colonna");
        System.out.println("Esempio: '0 1' per prima riga, colonna centrale.");
        System.out.println("-------------------------------------------------");

        // Stampa lo stato iniziale
        System.out.println(gioco.toString());

        while (partitaInCorso) {
            System.out.print("Fai la tua mossa (riga 0-2, colonna 0-2): ");

            if (scanner.hasNextInt()) {
                int x = scanner.nextInt();
                int y = scanner.nextInt();

                if (gioco.move(x, y)) {
                    System.out.println(gioco);

                    char vincitore = gioco.checkEnd();
                    if (vincitore != ' ') {
                        System.out.println("***************************");
                        System.out.println(" IL VINCITORE È: " + vincitore);
                        System.out.println("***************************");
                        partitaInCorso = false;
                    }
                    else if (gioco.checkTie()) {
                        System.out.println("--- PAREGGIO! Nessuna mossa rimasta. ---");
                        partitaInCorso = false;
                    }

                } else {
                    System.out.println("!! Mossa non valida (casella occupata o fuori limiti). Riprova. !!");
                }
            } else {
                System.out.println("Per favore inserisci due numeri validi.");
                scanner.next();
            }
        }

        scanner.close();
    }
}
