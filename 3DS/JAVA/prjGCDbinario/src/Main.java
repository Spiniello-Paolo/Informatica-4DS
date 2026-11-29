import java.util.Scanner;

public class Main {
    public static int binaryToInt(int bin) {
        int dec, resto, somma;

        dec = 0;
        somma = 1;

        while (bin > 0) {
            resto = bin % 10;
            dec += resto * somma;

            bin /= 10;
            somma *= 2;
        }

        return dec;
    }

    public static int calcolaGCD(int num1, int num2) {
        int temp;

        while (num2 != 0) {
            temp = num1;
            num1 = num2;
            num2 = temp % num1;
        }

        return num1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int n1, n2, gcd;

        System.out.println("Inserisci due numeri in binario:");
        n1 = input.nextInt();
        n2 = input.nextInt();

        gcd = calcolaGCD(binaryToInt(n1), binaryToInt(n2));

        System.out.println("Il GCD tra " + n1 + "b e " + n2 + "b è: " + gcd);

        input.close();
    }
}