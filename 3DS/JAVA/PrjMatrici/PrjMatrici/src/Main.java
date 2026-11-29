import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dim = 5;

        boolean[][][] alfabeto = new boolean[26][dim][dim];

        letteraA(alfabeto[0]);
        letteraB(alfabeto[1]);
        letteraC(alfabeto[2]);
        letteraD(alfabeto[3]);
        letteraE(alfabeto[4]);
        letteraF(alfabeto[5]);
        letteraG(alfabeto[6]);
        letteraH(alfabeto[7]);
        letteraI(alfabeto[8]);
        letteraJ(alfabeto[9]);
        letteraK(alfabeto[10]);
        letteraL(alfabeto[11]);
        letteraM(alfabeto[12]);
        letteraN(alfabeto[13]);
        letteraO(alfabeto[14]);
        letteraP(alfabeto[15]);
        letteraQ(alfabeto[16]);
        letteraR(alfabeto[17]);
        letteraS(alfabeto[18]);
        letteraT(alfabeto[19]);
        letteraU(alfabeto[20]);
        letteraV(alfabeto[21]);
        letteraW(alfabeto[22]);
        letteraX(alfabeto[23]);
        letteraY(alfabeto[24]);
        letteraZ(alfabeto[25]);

        String scritta;

        scritta = input.nextLine().toUpperCase();

        boolean[][][] frase = new boolean[scritta.length()][dim][dim];

        for (int i = 0; i < scritta.length(); i++) {
            char c = scritta.charAt(i);
            if (c == ' ') {
                frase[i] = new boolean[dim][dim];
            } else {
                frase[i] = alfabeto[c - 'A'];
            }
        }

        for (int i = 0; i < dim; i++) {
            for (int j = 0; j < scritta.length(); j++) {
                System.out.print(outputRiga(frase[j], i));
            }
            System.out.println();
        }
    }

    public static void colonna(boolean[][] lettera, int col) {
        for (int i = 0; i< lettera.length; i++) {
            lettera[i][col] = true;
        }
    }

    public static void riga(boolean[][] lettera, int rig) {
        for (int i = 0; i<lettera[rig].length; i++) {
            lettera[rig][i] = true;
        }
    }

    public static void letteraA(boolean[][] l) {
        colonna(l, 0);
        colonna(l, 4);
        riga(l, 0);
        riga(l, 2);
    }

    public static void letteraB(boolean[][] l) {
        letteraO(l);
        riga(l, 2);
        l[2][4] = false;
        l[0][4] = false;
        l[4][4] = false;
    }

    public static void letteraC(boolean[][] l) {
        colonna(l, 0);
        riga(l, 0);
        riga(l, 4);
    }

    public static void letteraD(boolean[][] l) {
        colonna(l, 0);
        l[0][1] = true;
        l[4][1] = true;
        l[0][2] = true;
        l[4][2] = true;
        l[1][3] = true;
        l[3][3] = true;
        l[2][4] = true;
    }

    public static void letteraE(boolean[][] l) {
        colonna(l, 0);
        riga(l, 0);
        riga(l, 2);
        riga(l, 4);
    }

    public static void letteraF(boolean[][] l) {
        colonna(l, 0);
        riga(l, 0);
        riga(l, 2);
    }

    public static void letteraG(boolean[][] l) {
        colonna(l, 0);
        colonna(l, 4);
        l[1][4] = false;
        riga(l, 0);
        riga(l, 4);
        riga(l, 2);
        l[2][1] = false;
    }

    public static void letteraH(boolean[][] l) {
        colonna(l, 0);
        riga(l, 2);
        colonna(l, 4);

    }

    public static void letteraI(boolean[][] l) {
        riga(l, 0);
        colonna(l, 2);
        riga(l, 4);
    }

    public static void letteraJ(boolean[][] l) {
        riga(l, 0);
        colonna(l, 3);
        riga(l, 4);
        l[4][4] = false;
    }

    public static void letteraK(boolean[][] l) {
        colonna(l, 0);
        l[2][1] = true;
        l[2][2] = true;
        l[1][3] = true;
        l[3][3] = true;
        l[0][4] = true;
        l[4][4] = true;
    }

    public static void letteraL(boolean[][] l) {
        colonna(l, 0);
        riga(l, 4);
    }

    public static void letteraM(boolean[][] l) {
        colonna(l, 0);
        colonna(l, 4);
        riga(l, 1);
        l[1][2] = false;
        l[2][2] = true;
    }

    public static void letteraN(boolean[][] l) {
        colonna(l, 0);
        colonna(l, 4);
        for (int i = 1; i<l.length-1; i++) {
            l[i][i] = true;
        }
    }

    public static void letteraO(boolean[][] l) {
        letteraU(l);
        riga(l, 0);
    }

    public static void letteraP(boolean[][] l) {
        colonna(l, 0);
        riga(l,0);
        riga(l, 2);
        l[1][4] = true;
    }

    public static void letteraQ(boolean[][] l) {
        letteraO(l);
        l[3][3] = true;
        l[4][3] = false;
        l[3][4] = false;
    }

    public static void letteraR(boolean[][] l) {
        letteraP(l);
        l[3][3] = true;
        l[4][4] = true;
    }

    public static void letteraS(boolean[][] l) {
        colonna(l, 0);
        l[3][0] = false;
        colonna(l, 4);
        l[1][4] = true;
        riga(l, 0);
        riga(l, 2);
        riga(l, 4);
    }

    public static void letteraT(boolean[][] l) {
        colonna(l, 2);
        riga(l, 0);
    }

    public static void letteraU(boolean[][] l) {
        riga(l, 4);
        colonna(l, 0);
        colonna(l, 4);
    }

    public static void letteraV(boolean[][] l) {
        l[0][0] = true;
        l[0][4] = true;
        l[1][0] = true;
        l[1][4] = true;
        l[2][0] = true;
        l[2][4] = true;
        l[3][1] = true;
        l[3][3] = true;
        l[4][2] = true;
    }

    public static void letteraW(boolean[][] l) {
        colonna(l, 0);
        l[4][0] = false;
        colonna(l, 4);
        l[4][4] = false;
        l[2][2] = true;
        l[3][2] = true;
        l[4][1] = true;
        l[4][3] = true;
    }

    public static void letteraX(boolean[][] l) {
        l[0][0] = true;
        l[0][4] = true;
        l[1][1] = true;
        l[1][3] = true;
        l[2][2] = true;
        l[3][1] = true;
        l[3][3] = true;
        l[4][0] = true;
        l[4][4] = true;
    }

    public static void letteraY(boolean[][] l) {
        l[0][0] = true;
        l[0][4] = true;
        l[1][1] = true;
        l[1][3] = true;
        l[2][2] = true;
        l[3][2] = true;
        l[4][2] = true;
    }

    public static void letteraZ(boolean[][] l) {
        riga(l, 0);
        riga(l, 4);
        l[1][3] = true;
        l[2][2] = true;
        l[3][1] = true;
    }

    public static String outputRiga(boolean[][] l, int r) {
        String res = "";

        for (int i = 0; i<l[0].length; i++) {
            if (l[r][i]) {
                res += "*";
            }
            else {
                res += " ";
            }
        }
        return res + " ";
    }
}