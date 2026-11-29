import java.lang.Math;
import java.util.Scanner;

public class Main {
    public static String funzioneDado(int faces, int N, int M) {
        int lancio;

        lancio = (int) Math.floor(Math.random() * faces) + 1;
        if (lancio < faces / 2) {
            for (int i = 0; i < N; i++) {
                lancio = (int) Math.floor(Math.random() * faces) + 1;

                if (lancio == 1) {
                    return "è uscito il valore minimo";
                }
            }
        }
        else {
            for (int i = 0; i < M; i++) {
                lancio = (int) Math.floor(Math.random() * faces) + 1;

                if (lancio == faces) {
                    return "è uscito il valore massimo";
                }
            }
        }
        return "Non è uscito un valore minimo ne uno massimo";
    }


    public static void main(String[] args) {
        int facce, N, M;

        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il numero di facce del dado:");
        facce = input.nextInt();

        System.out.println("Inserisci il numero di volte in cui lanciare il dado se esce un valore minore rispetto al valore medio:");
        N = input.nextInt();

        System.out.println("Inserisci il numero di volte in cui lanciare il dado se non esce un valore minore rispetto al valore medio:");
        M = input.nextInt();

        System.out.println(funzioneDado(facce, N, M));
    }
}