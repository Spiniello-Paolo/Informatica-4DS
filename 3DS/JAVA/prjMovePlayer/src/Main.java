import java.util.Scanner;

public class Main {
    public static void fillArray(char[] array, char valueToPut) {
        for (int i = 0; i < array.length; ++i) {
            array[i] = valueToPut;
        }
    }

    public static void followRoad(String path, int iPosition, int jPosition, char[][] field) {
        for (int i = 0; i < path.length(); ++i) {
            switch (path.charAt(i)) {
                case 'w' -> {
                    if (iPosition == 0) iPosition = field.length - 1;
                    else {
                        iPosition--;
                    }
                    field[iPosition][jPosition] = '|';
                }
                case 's' -> {
                    if (iPosition == field.length - 1) iPosition = 0;
                    else {
                        iPosition++;
                    }
                    field[iPosition][jPosition] = '|';
                }
                case 'a' -> {
                    if (jPosition == 0) jPosition = field[0].length - 1;
                    else {
                        jPosition--;
                    }
                    field[iPosition][jPosition] = '-';
                }
                case 'd' -> {
                    if (jPosition == field[0].length - 1) jPosition = 0;
                    else {
                        jPosition++;
                    }
                    field[iPosition][jPosition] = '-';
                }
            }

        }
        field[iPosition][jPosition] = 'X';
    }

    public static void outputRoad(char[][] field) {
        System.out.println("'x': inizio.");
        System.out.println("'X': fine.");

        for (int i = 0; i < field.length; ++i) {
            for (int j = 0; j < field[i].length; ++j) {
                System.out.print(field[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci la grandezza del campo: ");
        int N = input.nextInt();

        char[][] field = new char[N][N];

        for (int i = 0; i < field.length; ++i) {
            fillArray(field[i], 'O');
        }

        System.out.println("Inserisci i movimenti: ");
        String route = input.next();
        int startPosition = N / 2;

        followRoad(route, startPosition, startPosition, field);

        field[startPosition][startPosition] = 'x';

        outputRoad(field);
    }
}