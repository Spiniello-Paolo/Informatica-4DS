import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice = 0;

        PlayfairCipher cipher = new PlayfairCipher();

        while (choice != 3) {
            System.out.println("Scegli il cifrario da usare:\n" +
                    "1. Playfair\n" +
                    "2. Cesare\n" +
                    "3. Esci\n" +
                    "Scelta: ");

            choice = input.nextInt();

            try {
                if (choice == 1) {
                    cipher.menu();
                } else if (choice == 2) {
                    Cesare.menu();
                } else if (choice == 3) {
                    break;
                } else {
                    System.out.println("Scelta non valida");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
