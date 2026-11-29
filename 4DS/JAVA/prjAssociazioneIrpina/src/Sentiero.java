public class Sentiero {
    String codice;
    int lunghezza;
    int dislivello;

    public Sentiero(String codice, int lunghezza, int dislivello) {
        this.codice = codice;
        this.lunghezza = lunghezza;
        this.dislivello = dislivello;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public int getLunghezza() {
        return lunghezza;
    }

    public int getDislivello() {
        return dislivello;
    }

    @Override
    public String toString() {
        return "Sentiero: " + codice +
                "\nLunghezza: " + lunghezza +
                "\nDislivello: " + dislivello;
    }
}
