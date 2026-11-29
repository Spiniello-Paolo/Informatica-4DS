public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;

        try {
            System.out.println("Risultato: " + safeDivide(a, b));
        } catch (ArithmeticException e) {
            System.out.println(e);
        }

        int eta = -5;

        try {
            setAge(eta);
        } catch (IllegalArgumentException e) {
            System.out.println(e);
        }

        int[] array = {1, 2, 3, 4, 5};
        int idx = 6;

        try {
            int el = getElement(array, idx);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e);
        }

        BankAccount conto = new BankAccount();

        conto.deposit(100);

        try {
            conto.withdraw(101);
        } catch (InsuficientFundsException e) {
            System.out.println(e);
        }
    }

    public static int safeDivide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Impossibile dividere per 0");
        }

        return a / b;
    }

    public static void setAge(int age) {
        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Eta non valida");
        }
    }

    public static int getElement(int[] array, int index) {
        if (index >= array.length) {
            throw new IndexOutOfBoundsException("Indice non presente");
        }

        return array[index];
    }
}
