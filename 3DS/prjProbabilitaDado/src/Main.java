import java.lang.Math;
import java.util.Scanner;

public class Main {
    public static double calcDiffPerc(int nThrow, int faces){
        double randomNum, massimo = 0, minimo = nThrow, differenza;
        int[] counter = new int[faces];

        for(int i = 0; i < nThrow; i++){
            randomNum = Math.floor(Math.random()* faces) + 1;
            counter[(int) (randomNum - 1)]++;
        }

        for(int i = 0; i < counter.length; i++){
            if(massimo < counter[i]){
                massimo = counter[i];
            }
            if(minimo > counter[i]){
                minimo = counter[i];
            }
        }
        massimo = (massimo / nThrow) * 100;
        minimo = (minimo / nThrow) * 100;

        differenza = massimo - minimo;

        return differenza;
    }

    public static int probabilityCalculator(int number, int faces){
        int counter, nThrow;
        double randomNum, probability, cond;
        cond = (double) 1 / faces;
        probability = 0;
        counter = 0;
        nThrow = 0;

        while(probability != cond){
            nThrow++;
            randomNum = Math.floor(Math.random()* faces) + 1;

            if (randomNum == number){
                counter++;
            }

            probability = (double) counter / nThrow;
        }


        return nThrow;
    }

    public static int valueAppearence(int number, int times, int faces){
        double randomNum;
        int counter = 0;

        for(int i = 0; i < times; i++){
            randomNum = Math.floor(Math.random()* faces) + 1;

            if(randomNum == number){
                counter++;
            }
        }

        return counter;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] frequenze = new int[6];

        int num, numThrow, numero, lanci, appearance, lanciDado, faces;
        double diffProb;

        System.out.println("Inserisci il numero:");
        num = input.nextInt();

        System.out.println("Inserisci le facce del dado:");
        faces = input.nextInt();

        numThrow = probabilityCalculator(num, faces);


        System.out.println("Per raggiungere la probabilità dei lanci di un dado per il numero " + num + " sono serviti " + numThrow + " lanci.");

        System.out.println("Inserisci un'altro numero:");
        numero = input.nextInt();

        System.out.println("Inserisci le facce del dado:");
        faces = input.nextInt();

        System.out.println("Inserisci il numero di volte che vuoi lanciare il dado:");
        lanci = input.nextInt();

        appearance = valueAppearence(numero, lanci, faces);

        System.out.println("In " + lanci + " lanci il numero " + numero + " è uscito " + appearance + " volte.");

        System.out.println("Inserisci il numero di volte che vuoi lanciare il dado:");
        lanciDado = input.nextInt();

        System.out.println("Inserisci le facce del dado:");
        faces = input.nextInt();

        diffProb = calcDiffPerc(lanciDado, faces);

        System.out.println("La differenza tra la frequenza maggiore e quella minore è di " + diffProb + "%");

        input.close();
    }
}