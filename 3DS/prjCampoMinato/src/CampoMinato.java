import java.util.Random;
import java.util.Scanner;

public class CampoMinato {
    private String[][] campoScoperto;
    private String[][] campoNascosto;
    String bomba = "\uD83D\uDCA3";
    String fiore = "\uD83C\uDF3C";

    public CampoMinato(int col, int rig) {
        campoNascosto = new String[col][rig];
        campoScoperto = new String[col][rig];

        for (int i = 0; i< col; ++i) {
            for (int j = 0; j < rig; ++j) {
                int num = randomGeneration();
                campoNascosto[i][j] = "--";

                if (num == 1) campoNascosto[i][j] = bomba;
                if (num == 2) campoNascosto[i][j] = fiore;

                campoScoperto[i][j] = "--";
            }
        }
    }

    private int randomGeneration() {
        Random rnd = new Random();
        int random = rnd.nextInt(3);
        return random;
    }

    public void play(int x, int y) {
        campoScoperto[x][y] = campoNascosto[x][y];
    }
    private int countVal (String[][] m, String val) {
        int count = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                if (m[i][j] == val) {
                    count+=1;
                }
            }
        }
        return count;
    }

    private int checkWin() {
        int ris = 0;
        int nCelle = campoNascosto.length*campoNascosto[0].length;
        int fiori = countVal(campoNascosto, fiore);
        int bombe = countVal(campoNascosto, bomba);
        int i=0; int j=0;
        int fioriTrov=0; int bombeTrov=0;

        while(i<campoScoperto.length && fioriTrov<fiori && bombeTrov<bombe && i+j<nCelle) {
            while (j<campoScoperto[0].length && fioriTrov<fiori && bombeTrov<bombe && i+j<nCelle) {
                if (campoScoperto[i][j]==fiore) {
                    fioriTrov+=1;
                } else if (campoScoperto[i][j]==bomba) {
                    bombeTrov+=1;
                }
                j+=1;
            }
            i+=1;
        }

        if (bombeTrov==bombe) {
            ris=-1;
        } else if (fioriTrov==fiori) {
            ris=1;
        }

        return ris;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CampoMinato cmap = new CampoMinato(5, 5);

        for (int i = 0; i< cmap.campoScoperto.length; ++i) {
            for (int j = 0; j < cmap.campoScoperto[0].length; ++j) {
                System.out.print(cmap.campoNascosto[i][j]);
            }
            System.out.println();
        }

        System.out.println();

        for (int i = 0; i< cmap.campoScoperto.length; ++i) {
            for (int j = 0; j < cmap.campoScoperto[0].length; ++j) {
                System.out.print(cmap.campoScoperto[i][j]);
            }
            System.out.println();
        }


        int ris=0;
        while(ris!=-1 && ris!=1) {
            System.out.print("X: ");
            int x = input.nextInt();
            System.out.print("Y: ");
            int y = input.nextInt();
            input.nextLine();

            cmap.play(y, x);

            for (int i = 0; i< cmap.campoScoperto.length; ++i) {
                for (int j = 0; j < cmap.campoScoperto[0].length; ++j) {
                    System.out.print(cmap.campoScoperto[i][j]);
                }
                System.out.println();
            }

            ris = cmap.checkWin();
        }
    }
}
