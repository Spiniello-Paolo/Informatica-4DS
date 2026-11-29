public class Aereomobile {
    protected String codice;
    protected int nPosti;
    protected double spazioPasseggeri;

    public Aereomobile(String codice, int nPosti, double spazioPasseggeri) {
        this.codice = codice;
        this.nPosti = nPosti;
        this.spazioPasseggeri = spazioPasseggeri;
    }

    public String getCodice() {
        return codice;
    }

    public int getnPosti() {
        return nPosti;
    }

    public double getSpazioPasseggeri() {
        return spazioPasseggeri;
    }

    public String toString() {
        return "Aereomobile N°" + codice +
                "\n Numero posti: " + nPosti +
                "\n Spazio Passeggeri: " + spazioPasseggeri;
    }
}
