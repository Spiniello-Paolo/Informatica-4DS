import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int dimension = 100;
        boolean[][] grid = drawGrid(dimension);

        System.out.print("\033[H\033[2J");
        System.out.flush();

        for (int i = 0; i < 100000; i++) {
            updateMatrix(grid);

            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("Tick: " + (i + 1));
            outputMatrix(grid);
            Thread.sleep(1000);

            boolean someStillAlive = false;

            for (int j = 0; j < dimension; j++) {
                for (int k = 0; k < dimension; k++) {
                    if (grid[j][k]) {
                        someStillAlive = true;
                        break;
                    }
                }
                if (someStillAlive) break;
            }

            if (!someStillAlive) break;
        }
    }
    public static boolean[][] drawGrid(int dimension) {
        boolean[][] matrix = new boolean[dimension][dimension];
        Random rand = new Random();
        for (int i = 0; i<dimension; i++) {
             for (int j = 0; j<dimension; j++) {
                 matrix[i][j] = rand.nextBoolean();
             }
        }
        return matrix;
    }
    public static boolean[][] drawPersonalizedGrid(int dimension) {
        boolean[][] matrix = new boolean[dimension][dimension];
        System.out.println("Insert a state of the cells a (alive) o d (dead): ");
        Scanner input = new Scanner(System.in);
        String choose;
        for (int i = 0; i<dimension; i++) {
            for (int j = 0; j<dimension; j++) {
                System.out.print("Cella riga " + i + " colonna " + j + ": ");
                choose = input.next().strip().toLowerCase();
                if (choose.equals("end")) return matrix;
                if (choose.equals("raw")) break;
                if (choose.charAt(0) == 'a') {
                   matrix[i][j] = true;
                }
            }
        }
        return matrix;
    }
    public static void outputMatrix(boolean[][] matrix) {
        for (boolean row[] : matrix) {
            for (boolean cell : row) {
                if (cell) {
                    System.out.print("X ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    public static void updateMatrix(boolean[][] matrix) {
        int dimension = matrix.length;
        boolean[][] copy = new boolean[dimension][dimension];
        for (int i = 0; i<dimension; i++) {
            for (int j = 0; j<dimension; j++) {
                copy[i][j] = matrix[i][j];
            }
        }
        for (int i = 0; i<dimension; i++) {
            for (int j = 0; j<dimension; j++) {
                int counter = 0;
                for (int col = i-1; col <=i+1; col++) {
                    for (int rig = j-1; rig<=j+1; rig++) {
                        if (col != -1 && col != dimension && rig != -1 && rig != dimension) {
                            if (matrix[col][rig]) counter++;
                        }
                    }
                }
                if (matrix[i][j]) counter--;

                if (counter < 2) {
                    copy[i][j] = false;
                }
                else if (counter > 3) {
                    copy[i][j] = false;
                }
                else if (counter == 3) {
                    copy[i][j] = true;
                }
            }
        }
        for (int i = 0; i<dimension; i++) {
            for (int j = 0; j<dimension; j++) {
                matrix[i][j] = copy[i][j];
            }
        }
    }

}