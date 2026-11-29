import java.util.Scanner;

public class Main {
    public static void sort(double[] voti, String[] studenti) {
        double temp;
        int j, maxIdx;
        String temp1;

        for(int i = 0; i < voti.length; i++) {
            maxIdx = i;

            for(j = i + 1; j < voti.length; j++) {
                if(voti[maxIdx] < voti[j]) {
                    maxIdx = j;
                }
            }

            temp = voti[i];
            voti[i] = voti[maxIdx];
            voti[maxIdx] = temp;

            temp1 = studenti[i];
            studenti[i] = studenti[maxIdx];
            studenti[maxIdx] = temp1;
        }
    }

    public static void main(String[] args) {
        int N;
        double[] votiStudenti = new double[9];
        String[] nominativiStudenti = new String[9];

        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci il numero di persone all'interno della gradautoria:");
        N = input.nextInt();

        for(int i = 0; i < N; i++) {
            System.out.println();

            System.out.println("Inserisci il nominativo dello studente");
            nominativiStudenti[i] = input.next();

            System.out.println("Inserisci il voto dello studente " + nominativiStudenti[i]);
            votiStudenti[i] = input.nextDouble();
        }

        sort(votiStudenti, nominativiStudenti);

        for(int i = 0; i < N; i++) {
            System.out.println(nominativiStudenti[i] + ": " + votiStudenti[i]);
        }

        input.close();
    }
}