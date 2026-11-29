import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner (System.in);
    static int logicLength = 0;
    static int logicLengthCode = 0;

    public static void insertStringInt(String[] arrStr, int[] arrDouble, String[] arrStr1, int numToAdd, String strToAdd, String strToAdd1) {
        arrStr[logicLength] = strToAdd;
        arrDouble[logicLength] = numToAdd;
        arrStr1[logicLength] = strToAdd1;

        logicLength++;
    }

    public static void sort(String[] arrStr, int[] arrInt, String[] arrString) {
        int temp;
        int minIdx;
        String tempStr;

        for (int i = 0; i < logicLength; i++) {
            minIdx = i;
            for (int j = i + 1; j < logicLength; j++) {
                if (arrStr[minIdx].compareToIgnoreCase(arrStr[j]) > 0) {
                    minIdx = j;
                }
            }
            temp = arrInt[minIdx];
            arrInt[minIdx] = arrInt[i];
            arrInt[i] = temp;

            tempStr = arrStr[minIdx];
            arrStr[minIdx] = arrStr[i];
            arrStr[i] = tempStr;

            tempStr = arrString[minIdx];
            arrString[minIdx] = arrString[i];
            arrString[i] = tempStr;
        }
    }

    public static void codeGeneration(String[] name, String[] surname, int[] ages, String[] code) {
        int annoCorrente = 2025;
        for (int i = 0; i < logicLength; i++) {
            String parteNome = name[i].substring(0, 3);

            String parteCognome = "";
            if (surname[i].length() <= 4) {
                parteCognome = surname[i];
            } else {
                parteCognome = surname[i].substring(surname[i].length() - 4);
            }

            int annoNascita = annoCorrente - ages[i];
            code[i] = (parteNome + parteCognome + annoNascita).toUpperCase();
        }
    }

    public static void underAgeCode(int[] ages, String[] allCode, String[] underAgesCode, int minAge) {
        for (int i = 0; i < logicLength; i++) {
            if (ages[i] <= minAge) {
                underAgesCode[logicLengthCode] = allCode[i];
                logicLengthCode++;
            }
        }
    }

    public static void main(String[] args) {
        String[] surname = new String[10];
        String[] name = new String[10];
        int[] ages = new int[10];
        
        String[] code = new String[10];

        int minAges = 40;
        String[] under40code = new String[10];

        String strToAdd;
        String strToAdd1;
        int numToAdd;

        System.out.println("Inserisci il numero di materie iniziali.");
        logicLength = input.nextInt();

        for (int i = 0; i < logicLength; i++) {
            System.out.println("Inserisci il nome da aggiungere: ");
            strToAdd = input.next().toLowerCase();

            System.out.println("Inserisci il numero da aggiungere: ");
            numToAdd = input.nextInt();

            System.out.println("Inserisci il cognome da aggiungere: ");
            strToAdd1 = input.next().toLowerCase();

            insertStringInt(surname, ages, name, numToAdd, strToAdd, strToAdd1);
        }

        codeGeneration(name, surname, ages, code);

        for (int i = 0; i < logicLength; i++) {
            System.out.println("Codice di " + name[i] + ": " + code[i]);
        }

        sort(surname, ages, name);
        underAgeCode(ages, code, under40code, minAges);

    }
}
