import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner (System.in);
    static int physicLength = 0;

    public static void insertStringDouble(String[] arrStr, double[] arrDouble, double numToAdd, String strToAdd) {
        arrStr[physicLength] = strToAdd;
        arrDouble[physicLength] = numToAdd;

        physicLength++;
    }

    public static void leftShiftFromMid(String[] arrStr, double[] arrDouble, int start) {
        for (int i = start; i < physicLength; i++) {
            arrStr[i] = arrStr[i + 1];
            arrDouble[i] = arrDouble[i + 1];
        }
    }

    public static void removeStringDouble(String[] arrStr, double[] arrDouble, String toRemove) {

        for (int i = 0; i < physicLength; i++) {
            if (arrStr[i].equals(toRemove)) {
                    leftShiftFromMid(arrStr, arrDouble, i);
            }
        }

        physicLength--;
    }

    public static void sort(String[] arrStr, double[] arrDouble) {
        double temp;
        int j;
        String tempStr;

        for (int i = 1; i < physicLength; i++) {
            j = i;
            while (j > 0 && arrDouble[j] < arrDouble[j - 1]) {
                temp = arrDouble[j];
                arrDouble[j] = arrDouble[j - 1];
                arrDouble[j - 1] = temp;

                tempStr = arrStr[j];
                arrStr[j] = arrStr[j - 1];
                arrStr[j - 1] = tempStr;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        String[] subject = new String[60];
        double[] meanVote = new double[60];

        String option;
        String strToAdd;
        String toRemove;
        double numToAdd;
        boolean flag = true;

        System.out.println("Inserisci il numero di materie iniziali.");
        physicLength = input.nextInt();

        for (int i = 0; i < physicLength; i++) {
            System.out.println("Inserisci la stringa da aggiungere: ");
            strToAdd = input.next();

            System.out.println("Inserisci il numero da aggiungere: ");
            numToAdd = input.nextDouble();

            insertStringDouble(subject, meanVote, numToAdd, strToAdd);
        }

        while (flag) {
            System.out.println("Inserisci 'add' per aggiungere un elelemto dall'array.");
            System.out.println("Inserisci 'remove' per togliere un elemento dall'array.");
            System.out.println("Inserisci 'exit' per uscire dal menu.");
            option = input.next().toLowerCase();

            switch (option) {
                case "add":
                    System.out.println("Inserisci la stringa da aggiungere: ");
                    strToAdd = input.next().toLowerCase();

                    System.out.println("Inserisci il numero da aggiungere: ");
                    numToAdd = input.nextDouble();

                    insertStringDouble(subject, meanVote, numToAdd, strToAdd);
                    sort(subject, meanVote);
                    break;
                case "remove":
                    System.out.println("Inserisci la stringa da rimuovere: ");
                    toRemove = input.next().toLowerCase();

                    removeStringDouble(subject, meanVote, toRemove);
                    break;
                case "exit":
                    flag = false;
                    break;
            }
        }
    }
}