import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class PlayfairCipher {
    private char[][] key;

    PlayfairCipher() {
        this.key = new char[5][5];
    }

    public String encrypt(String text, String key) {
        createMatrix(key);
        text = formatString(text);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i+= 2) {
            char c1 = text.charAt(i);
            int[] c1Pos = findCharInMatrix(this.key, c1);

            char c2 = text.charAt(i+1);
            int[] c2Pos = findCharInMatrix(this.key, c2);

            if (c1Pos[0] == c2Pos[0]) {
                sb.append(this.key[c1Pos[0]][(c1Pos[1] + 1) % 5]);
                sb.append(this.key[c2Pos[0]][(c2Pos[1] + 1) % 5]);
            }
            else if (c1Pos[1] == c2Pos[1]) {
                sb.append(this.key[(c1Pos[0] + 1) % 5][c1Pos[1]]);
                sb.append(this.key[(c2Pos[0] + 1) % 5][c2Pos[1]]);
            }
            else {
                sb.append(this.key[c1Pos[0]][c2Pos[1]]);
                sb.append(this.key[c2Pos[0]][c1Pos[1]]);
            }
        }

        return sb.toString();
    }

    public String decrypt(String text, String key) {
        createMatrix(key);
        text = text.toUpperCase().replaceAll("[^A-Z]", "").replace("W", "U");

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i+= 2) {
            char c1 = text.charAt(i);
            int[] c1Pos = findCharInMatrix(this.key, c1);

            char c2 = text.charAt(i+1);
            int[] c2Pos = findCharInMatrix(this.key, c2);

            if (c1Pos[0] == c2Pos[0]) {
                sb.append(this.key[c1Pos[0]][(c1Pos[1] + 4) % 5]);
                sb.append(this.key[c2Pos[0]][(c2Pos[1] + 4) % 5]);
            }
            else if (c1Pos[1] == c2Pos[1]) {
                sb.append(this.key[(c1Pos[0] + 4) % 5][c1Pos[1]]);
                sb.append(this.key[(c2Pos[0] + 4) % 5][c2Pos[1]]);
            }
            else {
                sb.append(this.key[c1Pos[0]][c2Pos[1]]);
                sb.append(this.key[c2Pos[0]][c1Pos[1]]);
            }
        }

        return sb.toString();
    }

    private int[] findCharInMatrix(char[][] matrix, char key) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == key) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    private String formatString(String text) {
        text = text.toUpperCase().replaceAll("[^A-Z]", "").replace("W", "U");
        StringBuilder sb = new StringBuilder();

        char lastChar = 'W';

        for (char c : text.toCharArray()) {
            if (lastChar != c) {
                sb.append(c);
                lastChar = c;
            }
        }

        if (sb.length() % 2 != 0) sb.append("X");

        return sb.toString();
    }

    private void createMatrix(String key) {
        key = key.toUpperCase().replaceAll("[^A-Z]", "").replace("W", "U");

        boolean[] used = new boolean[26];
        used['W' - 'A'] = true;

        StringBuilder sb = new StringBuilder();

        for (char c : key.toCharArray()) {
            if (!used[c - 'A']) {
                sb.append(c);
                used[c - 'A'] = true;
            }
        }

        for (int i = 0; i < used.length; ++i) {
            if (!used[i]) {
                sb.append((char) ('A' + i));
            }
        }

        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 5; ++j) {
                this.key[i][j] = sb.charAt((i * 5) + j);
            }
        }
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        int choice = 0;

        System.out.print("=== CIFRARIO DI PLAYFIAR ===\n" +
                "1. Cifra messaggio (da file)\n" +
                "2. Decifra messaggio (da file)\n");

        choice = sc.nextInt();

        try {
            switch (choice) {
                case 1: {
                    BufferedReader reader = new BufferedReader(new FileReader("input/messaggio_da_cifrare_playfair.txt"));
                    String riga;
                    StringBuilder sb = new StringBuilder();

                    while ((riga = reader.readLine()) != null) {
                        sb.append(riga);
                    }
                    reader.close();

                    String testoDaCifrare = sb.toString();

                    BufferedReader reader2 = new BufferedReader(new FileReader("input/chiave_cifratura.txt"));
                    sb = new StringBuilder();

                    while ((riga = reader2.readLine()) != null) {
                        sb.append(riga);
                    }
                    reader2.close();

                    String chiave = sb.toString();

                    String messaggioCifrato = encrypt(testoDaCifrare, chiave);

                    BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/risultato_playfair.txt"));

                    writer1.write("Messaggio cifrato: " + messaggioCifrato);
                    writer1.newLine();
                    writer1.close();

                    BufferedWriter writer2 = new BufferedWriter(new FileWriter("input/messaggio_cifrato_playfair.txt"));

                    writer2.write(messaggioCifrato);
                    writer2.newLine();
                    writer2.close();
                }

                case 2: {
                    BufferedReader reader = new BufferedReader(new FileReader("input/messaggio_cifrato_playfair.txt"));
                    String riga;
                    StringBuilder testo = new StringBuilder();

                    while ((riga = reader.readLine()) != null) {
                        testo.append(riga);
                    }
                    reader.close();

                    String testoDaDecifrare = testo.toString();

                    BufferedReader reader1 = new BufferedReader(new FileReader("input/chiave_cifratura.txt"));
                    testo = new StringBuilder();

                    while ((riga = reader1.readLine()) != null) {
                        testo.append(riga);
                    }
                    reader1.close();

                    String chiave = testo.toString();

                    String messaggioDecifrato =  decrypt(testoDaDecifrare, chiave);

                    BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/risultato_playfair.txt"));

                    writer1.write("Messaggio decifrato: " + messaggioDecifrato);
                    writer1.newLine();
                    writer1.close();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
