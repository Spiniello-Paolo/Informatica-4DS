import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int numero, nCifre, cifra, temp;
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il numero: ");
        numero = input.nextInt();
        nCifre = 0;
        temp = numero;

        while (temp > 0) {
            cifra = temp % 10;
            temp /= 10;
            nCifre += 1;
            System.out.println("La cifra N°" + nCifre + " del tuo numero è: " + cifra);
        }

        input.close();
    }
}