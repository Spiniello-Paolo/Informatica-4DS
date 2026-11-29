import java.util.Scanner;

public class Vignere {
    public static String cifra(String messaggio, String chiave) {
        System.out.println("La chiave: " + chiave);
        int lenChiave = chiave.length();
        int n = 0;
        StringBuilder risultato = new StringBuilder();

        for (int i = 0; i < messaggio.length(); i++) {
            char m = messaggio.charAt(i);
            char k = chiave.charAt(n % lenChiave);

            if (Character.isLetter(k)) {
                int posizione = 0;
                int spostamento = 0;
                int nuovaPosizione = 0;

                if (Character.isUpperCase(m)) {
                    posizione = m - 'A';
                    spostamento = Character.toUpperCase(k) - 'A';
                    nuovaPosizione = ((posizione + spostamento) % 26) + 'A';

                    risultato.append((char) nuovaPosizione);
                }
                else if (Character.isLowerCase(m)) {
                    posizione = m - 'a';
                    spostamento = Character.toLowerCase(k) - 'a';
                    nuovaPosizione = (posizione + spostamento) % 26 + 'a';

                    risultato.append((char) nuovaPosizione);
                }
                ++n;

                System.out.println(m + "--> pos:" + posizione + " | chiave: " + k + " | shift: " + spostamento + " | nuova: " + (char) nuovaPosizione);
            }
            else {
                risultato.append(m);
            }
        }

        return risultato.toString();
    }

    public static String decifra(String messaggio, String chiave) {
        StringBuilder chiaveInversa = new StringBuilder();

        for (int i = 0; i < chiave.length(); i++) {
            char k = chiave.charAt(i);

            if (Character.isUpperCase(k)) {
                int valore = k - 'A';
                int nuovoValore = (26 - valore) % 26;

                chiaveInversa.append((char) (nuovoValore + 'A'));
            }
            else if (Character.isLowerCase(k)) {
                int valore = k - 'a';
                int nuovoValore = (26 - valore) % 26;

                chiaveInversa.append((char) (nuovoValore + 'a'));
            }
            else {
                chiaveInversa.append(k);
            }
        }

        System.out.println("Chiave invertita: " + chiaveInversa.toString() + "\ns");

        return cifra(messaggio, chiaveInversa.toString());
    }

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Menu:");
            System.out.println("1) Cifra");
            System.out.println("2) Decifra");
            System.out.println("3) Esci");
            System.out.println("Scelta: ");

            int scelta = sc.nextInt();

            sc.nextLine();

            switch (scelta) {
                case 1: {
                    System.out.println("Inserisci il testo da cifrare: ");
                    String plainText = sc.nextLine();

                    System.out.println("Inserisci la chiave della cifratura: ");
                    String k = sc.nextLine();

                    System.out.println("Testo cifrato: " + cifra(plainText, k));
                    break;
                }

                case 2: {
                    System.out.println("Inserisci il testo da decifrare: ");
                    String cipherText = sc.nextLine();

                    System.out.println("Inserisci la chiave della cifratura: ");
                    String k = sc.nextLine();

                    System.out.println("Testo decifrato: " + decifra(cipherText, k));
                    break;
                }

                case 3: {
                    System.out.println("Arresto del programma...");
                    break;
                }

                default: {
                    System.out.println("Input non riconosciuto.");
                }
            }

            if (scelta == 3) {
                break;
            }
        }
    }
}
