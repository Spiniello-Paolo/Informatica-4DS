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

    public static String analisiFrequenza(String text) {
        int[] frequency = new int[26];
        char[] alfabeto = new char[26];

        for (int i = 0; i < 26; i++) {
            alfabeto[i] = (char) ('a' + i);
        }

        text = text.toLowerCase();

        for (int i = 0; i < text.length(); ++i) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                frequency[ch - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 25 - i; j++) {
                if (frequency[j] < frequency[j + 1]) {
                    int tempFreq = frequency[j];
                    frequency[j] = frequency[j + 1];
                    frequency[j + 1] = tempFreq;

                    char tempChar = alfabeto[j];
                    alfabeto[j] = alfabeto[j + 1];
                    alfabeto[j + 1] = tempChar;
                }
            }
        }

        StringBuilder analisiFrequenze = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            if (frequency[i] > 0) {
                analisiFrequenze.append(alfabeto[i] + " : " + frequency[i] + "\n");
            }
        }

        return analisiFrequenze.toString();
    }


}