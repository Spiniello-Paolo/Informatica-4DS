import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.text.DateFormat;
import java.util.TimeZone;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int scelta = 0;

        while (scelta != 6) {
            System.out.println("=== CIFRARIO DI CESARE ===\n" +
                                "1. Cifra messaggio (da file)\n" +
                                "2. Decifra messaggio (da file)\n" +
                                "3. Analisi frequenze (testo italiano)\n" +
                                "4. Decifratura automatica intelligente\n" +
                                "5. Brute force con dizionario\n" +
                                "6. Esci\n" +
                                "Scelta:");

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

                        break;
                    }

                    case 3: {
                        File f = new File("output/frequenze_italiano.txt");
                        String frequenze;

                        if (f.exists() && f.length() > 0) {
                            BufferedReader reader = new BufferedReader(new FileReader(f));
                            String riga;
                            StringBuilder testo = new StringBuilder();

                            while ((riga = reader.readLine()) != null) {
                                testo.append(riga).append("\n");
                            }

                            reader.close();

                            frequenze = testo.toString();

                            System.out.println(frequenze);
                        } else {
                            BufferedReader reader = new BufferedReader(new FileReader("input/testo_italiano.txt"));
                            String riga;
                            StringBuilder testo = new StringBuilder();

                            while ((riga = reader.readLine()) != null) {
                                testo.append(riga);
                            }

                            reader.close();

                            frequenze = testo.toString();

                            BufferedWriter writer = new BufferedWriter(new FileWriter("output/frequenze_italiano.txt"));

                            writer.write(Cesare.analisiFrequenza(frequenze));
                            writer.newLine();
                            writer.close();
                        }

                        BufferedWriter writer = new BufferedWriter(new FileWriter("output/log.txt", true));

                        TimeZone tz = TimeZone.getTimeZone("UTC");
                        DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        df.setTimeZone(tz);
                        String nowAsISO = df.format(new Date());


                        writer.write('[' + nowAsISO + "] Analisi frequenze testo italiano");
                        writer.newLine();
                        writer.close();

                        break;
                    }

                    case 4: {
                        File f = new File("output/frequenze_messaggio_cifrato.txt");
                        String frequenze;

                        if (f.exists() && f.length() > 0) {
                            BufferedReader reader = new BufferedReader(new FileReader(f));
                            String riga;
                            StringBuilder testo = new StringBuilder();

                            while ((riga = reader.readLine()) != null) {
                                testo.append(riga).append("\n");
                            }

                            reader.close();

                            frequenze = testo.toString();
                        } else {
                            BufferedReader reader = new BufferedReader(new FileReader("input/messaggio_cifrato.txt"));
                            String riga;
                            StringBuilder testo = new StringBuilder();

                            while ((riga = reader.readLine()) != null) {
                                testo.append(riga);
                            }

                            reader.close();

                            String testoCifrato = testo.toString();

                            BufferedWriter writer = new BufferedWriter(new FileWriter("output/frequenze_messaggio_cifrato.txt"));

                            writer.write(Cesare.analisiFrequenza(testoCifrato));
                            writer.newLine();
                            writer.close();
                        }

                        char decifrato = 'n';
                        String riga1;

                        BufferedReader reader1 = new BufferedReader(new FileReader("output/frequenze_italiano.txt"));
                        BufferedReader reader2 = new BufferedReader(new FileReader("output/frequenze_messaggio_cifrato.txt"));
                        BufferedReader reader3 = new BufferedReader(new FileReader("input/messaggio_cifrato.txt"));

                        String riga;
                        StringBuilder testo = new StringBuilder();

                        while ((riga = reader3.readLine()) != null) {
                            testo.append(riga);
                        }

                        reader3.close();

                        String testoCifrato = testo.toString();

                        char charToDetect = reader2.readLine().charAt(0);
                        reader2.close();

                        while (decifrato != 'y' && (riga1 = reader1.readLine()) != null) {
                            char charPiuUsato = riga1.charAt(0);

                            int shift = charToDetect - charPiuUsato;

                            if (shift < 0) {
                                shift *= -1;
                            } else {
                                shift = 26 - shift;
                            }

                            if (testoCifrato.length() > 20) {
                                testoCifrato = testoCifrato.substring(0, 20) + "...";
                            }

                            System.out.println(Cesare.decifra(testoCifrato, shift));

                            System.out.println("Ho decifrato il file? (shift: " + shift + ") (Y / n): ");
                            decifrato = sc.next().toLowerCase().trim().charAt(0);

                            BufferedWriter writer = new BufferedWriter(new FileWriter("output/log.txt", true));

                            TimeZone tz = TimeZone.getTimeZone("UTC");
                            DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                            df.setTimeZone(tz);
                            String nowAsISO = df.format(new Date());

                            writer.write('[' + nowAsISO + "] decifratura intelligente del messaggio: ''" + testoCifrato + "'' con shift: " + shift);
                            writer.newLine();
                            writer.close();
                        }

                        reader1.close();

                        break;
                    }

                    case 5: {
                        BufferedReader reader1 = new BufferedReader(new FileReader("input/messaggio_cifrato.txt"));
                        String riga1;
                        StringBuilder testo = new StringBuilder();

                        while ((riga1 = reader1.readLine()) != null) {
                            testo.append(riga1).append(" ");
                        }
                        reader1.close();

                        String testoDaDecifrare = testo.toString();
                        String testoDecifrato = "";
                        boolean trovato = false;

                        for (int shift = 0; shift < 26; shift++) {
                            testoDecifrato = Cesare.decifra(testoDaDecifrare, shift);

                            //seleziona la prima parola da comparare con quelle del dizionario per cercare una chiave di decifrazione compatibile
                            //divido il testo decifrato per ogni parola e prendo la prima, dopo rimuovo tutti i caratteri che non siano lettere per rendere la parola compatibile con quelle del dizionario
                            String primaParola = testoDecifrato.split(" ")[0].toLowerCase().replaceAll("[^a-z]", "");

                            BufferedReader reader = new BufferedReader(new FileReader("input/110000_parole_italiane_con_nomi_propri.txt"));
                            String riga;

                            while ((riga = reader.readLine()) != null) {
                                String parola = riga.trim();

                                if (parola.equalsIgnoreCase(primaParola)) {
                                    if (testoDaDecifrare.length() > 20) {
                                        testoDaDecifrare = testoDaDecifrare.substring(0, 20) + "...";
                                        testoDecifrato = testoDecifrato.substring(0, 20) + "...";
                                    }

                                    System.out.println("Decifrato " + testoDaDecifrare + " con brute force intelligente con shift " + shift);
                                    System.out.println(testoDecifrato);
                                    trovato = true;
                                    break;
                                }
                            }
                            reader.close();

                            if (trovato) break;
                        }

                        if (!trovato) {
                            System.out.println("Decifratura brute force avanzata non riuscita.");
                        }

                        BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/log.txt", true));

                        TimeZone tz = TimeZone.getTimeZone("UTC");
                        DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        df.setTimeZone(tz);
                        String nowAsISO = df.format(new Date());

                        if (testoDaDecifrare.length() > 20) {
                            testoDaDecifrare = testoDaDecifrare.substring(0, 20) + "...";
                        }


                        writer1.write('[' + nowAsISO + "] decifratura brute force intelligente del messaggio: ''" + testoDaDecifrare);
                        writer1.newLine();
                        writer1.close();

                        break;
                    }

                    case 6: {
                        System.out.println("Chiusura del programma in corso...");

                        BufferedWriter writer1 = new BufferedWriter(new FileWriter("output/log.txt", true));

                        TimeZone tz = TimeZone.getTimeZone("UTC");
                        DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        df.setTimeZone(tz);
                        String nowAsISO = df.format(new Date());

                        writer1.write('[' + nowAsISO + "] uscita dal programma");
                        writer1.newLine();
                        writer1.close();

                        break;
                    }

                    default: {
                        System.out.println("Input non interpretato.\n");

                        break;
                    }
                }
            } catch (Exception e) {
                BufferedWriter writer = new BufferedWriter(new FileWriter("output/log.txt", true));

                TimeZone tz = TimeZone.getTimeZone("UTC");
                DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                df.setTimeZone(tz);
                String nowAsISO = df.format(new Date());

                writer.write('[' + nowAsISO + "] " + e);
                writer.newLine();
                writer.close();
            }
        }
    }
}