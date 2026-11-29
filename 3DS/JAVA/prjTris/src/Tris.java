public class Tris {
    private char[][] table;
    private char actualPlayer;

    public Tris(){
        table = new char[3][3];

        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                table[i][j] = ' ';
            }
        }

        actualPlayer = 'X';
    }

    public boolean moveIsPossible(int x, int y) {
        if (x < 0 || x >= 3 || y < 0 || y >= 3) {
            return false;
        }

        return table[x][y] == ' ';
    }

    public boolean move(int x, int y) {
        if (moveIsPossible(x, y)) {
            table[x][y] = actualPlayer;

            if (actualPlayer == 'X') {
                actualPlayer = 'O';
            } else {
                actualPlayer = 'X';
            }

            return true;
        }
        return false;
    }

    public char checkEnd() {
        for (int i = 0; i < 3; i++) {
            if (table[i][0] != ' ' && table[i][0] == table[i][1] && table[i][1] == table[i][2]) {
                return table[i][0];
            }
            if (table[0][i] != ' ' && table[0][i] == table[1][i] && table[1][i] == table[2][i]) {
                return table[0][i];
            }
        }

        if (table[1][1] != ' ') {
            if (table[0][0] == table[1][1] && table[1][1] == table[2][2]) {
                return table[1][1];
            }
            if (table[0][2] == table[1][1] && table[1][1] == table[2][0]) {
                return table[1][1];
            }
        }

        return ' ';
    }

    public boolean checkTie() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (table[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public String toString() {
        String stringTable = "";

        for (int i = 0; i < 3; ++i) {
            stringTable += "" + table[i][0] + '|' + table[i][1] + '|' + table[i][2];

            if (i < 2) {
                stringTable += "\n-----\n";
            }
        }
        return stringTable + "\n";
    }
}
