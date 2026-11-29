public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int num, int den) {
        setNumerator(num);
        setDenominator(den);
    }

    public void setNumerator(int num) {
        numerator = num;
    }

    public void setDenominator(int den) {
        if (den != 0) denominator = den;
        else denominator = 1;

        if (den < 0) {
            denominator *= -1;
            numerator *= -1;
        }
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public float result() {
        return (float) numerator / denominator;
    }

    private int mcd(int num, int den) {
        int temp;

        while(den != 0){
            temp = num;
            num = den;
            den = temp % num;
        }
        return num;
    }

    public void minimumTerms() {
        int div = mcd(numerator, denominator);

        numerator /= div;
        denominator /= div;
    }

    public boolean isPropria() {
        return denominator > numerator;
    }

    public boolean isApparente() {
        return numerator >= denominator && numerator % denominator == 0;
    }

    public String toString() {
        return numerator + " / " + denominator;
    }
}
