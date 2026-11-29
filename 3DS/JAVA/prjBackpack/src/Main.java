import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quanti oggetti vuoi inserire nel magazzino? ");
        int numeroOggetti = scanner.nextInt();
        scanner.nextLine(); // Consuma il newline

        Magazzino magazzino = new Magazzino(numeroOggetti);

        for (int i = 0; i < numeroOggetti; i++) {
            System.out.println("\nInserimento oggetto " + (i + 1) + ":");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Peso: ");
            int peso = scanner.nextInt();

            System.out.print("Valore: ");
            int valore = scanner.nextInt();
            scanner.nextLine(); // Consuma il newline

            magazzino.aggiungiOggetto(new Oggetto(nome, peso, valore));
        }

        System.out.println("\nOggetti presenti nel magazzino:");

        System.out.println(magazzino.toString());

        System.out.print("\nInserisci la capacità massima dello zaino: ");
        int capacitaZaino = scanner.nextInt();

        System.out.println("\nCalcolo della soluzione in corso...");

        Oggetto[] disponibili = magazzino.getOggettiDisponibili();
        Zaino zainoOttimizzato = Zaino.ottimizzaZaino(capacitaZaino, disponibili);

        System.out.println("\nLa migliore combinazione è: \n" + zainoOttimizzato);
        System.out.println("\nGli oggetti inseriti nello zaino sono:");

        Oggetto[] contenuti = zainoOttimizzato.getOggettiContenuti();

        for (int i = 0; i < contenuti.length; i++) {
            System.out.println("- " + contenuti[i].getNome());
        }

        scanner.close();
    }
}
