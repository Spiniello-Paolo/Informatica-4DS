import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.TimeZone;

public class Cesare {
    public static String cifra(String plainText, int k) {
        StringBuilder cipherText = new StringBuilder();
        k = k % 26;

        for (int i = 0; i < plainText.length(); ++i) {
            char c = plainText.charAt(i);

            if (Character.isLowerCase(c)) {
                cipherText.append((char) ((c - 'a' + k) % 26 + 'a'));
            } else if (Character.isUpperCase(c)) {
                cipherText.append((char) ((c - 'A' + k) % 26 + 'A'));
            } else {
                cipherText.append(c);
            }
        }

        return cipherText.toString();
    }

    public static String decifra(String cipherText, int k) {
        return cifra(cipherText, 26 - (k % 26));
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        int scelta = 0;

        System.out.print("=== CIFRARIO DI CESARE ===\n" +
                "1. Cifra messaggio (da file)\n" +
                "2. Decifra messaggio (da file)\n");

        scelta = sc.nextInt();

        try {
            switch (scelta) {
                case 1: {
                    BufferedReader reader = new BufferedReader(new FileReader("input/messaggio_da_cifrare.txt"));
                    String riga;
                    StringBuilder testo = new StringBuilder();

                    while ((riga = reader.readLine()) != null) {
                        testo.append(riga);
                    }
                    reader.close();

                    String testoDaCifrare = testo.toString();

                    reader = new BufferedReader(new FileReader("input/shift.txt"));
                    int shift = 0;

                    while ((riga = reader.readLine()) != null) {
                        shift = Integer.parseInt(riga.trim());
                    }
                    reader.close();

                    String messaggioCifrato = Cesare.cifra(testoDaCifrare, shift);

                    BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/risultato.txt"));

                    writer1.write("Messaggio cifrato: " + messaggioCifrato);
                    writer1.newLine();
                    writer1.close();

                    BufferedWriter writer2 = new BufferedWriter(new FileWriter("input/messaggio_cifrato.txt"));

                    writer2.write(messaggioCifrato);
                    writer2.newLine();
                    writer2.close();

                    System.out.println("Messaggio cifrato salvato in output/risultato.txt\n");

                    /*
                    BufferedWriter writer = new BufferedWriter(new FileWriter("output/log.txt", true));

                    TimeZone tz = TimeZone.getTimeZone("UTC");
                    DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                    df.setTimeZone(tz);
                    String nowAsISO = df.format(new Date());

                    if (testoDaCifrare.length() > 20) {
                        testoDaCifrare = testoDaCifrare.substring(0, 20) + "...";
                    }

                    writer.write('[' + nowAsISO + "] cifratura del messaggio: ''" + testoDaCifrare + "'' con shift: " + shift);
                    writer.newLine();
                    writer.close();
                     */

                    break;
                }

                case 2: {
                    BufferedReader reader = new BufferedReader(new FileReader("input/messaggio_cifrato.txt"));
                    String riga;
                    StringBuilder testo = new StringBuilder();

                    while ((riga = reader.readLine()) != null) {
                        testo.append(riga);
                    }
                    reader.close();

                    String testoDaDecifrare = testo.toString();

                    reader = new BufferedReader(new FileReader("input/shift.txt"));
                    int shift = 0;

                    while ((riga = reader.readLine()) != null) {
                        shift = Integer.parseInt(riga.trim());
                    }
                    reader.close();

                    String messaggioDecifrato = Cesare.decifra(testoDaDecifrare, shift);

                    BufferedWriter writer = new BufferedWriter(new FileWriter("output/risultato.txt"));

                    writer.write("Messaggio decifrato: " + messaggioDecifrato);
                    writer.newLine();
                    writer.close();

                    System.out.println("Messaggio decifrato salvato in output/risultato.txt\n");

                    /*
                    BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/log.txt", true));

                    TimeZone tz = TimeZone.getTimeZone("UTC");
                    DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                    df.setTimeZone(tz);
                    String nowAsISO = df.format(new Date());

                    if (testoDaDecifrare.length() > 20) {
                        testoDaDecifrare = testoDaDecifrare.substring(0, 20) + "...";
                    }


                    writer1.write('[' + nowAsISO + "] decifratura del messaggio: ''" + testoDaDecifrare + "'' con shift: " + shift);
                    writer1.newLine();
                    writer1.close();
                    */

                    break;
                }
                default: {
                    System.out.println("Scelta non valida!");
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
