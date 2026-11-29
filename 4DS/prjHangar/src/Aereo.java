public class Aereo extends Aereomobile {
    private int potenza;

    public Aereo(String codice, int nPosti, double spazioPasseggeri, int potenza) {
        super(codice, nPosti, spazioPasseggeri);
        this.potenza = potenza;
    }

    public int getPotenza() {
        return potenza;
    }

    public String toString() {
        return "Aereo N°" + codice +
                "\n Numero posti: " + nPosti +
                "\n Spazio Passeggeri: " + spazioPasseggeri +
                "\n Potenza: " + potenza;
    }
}
