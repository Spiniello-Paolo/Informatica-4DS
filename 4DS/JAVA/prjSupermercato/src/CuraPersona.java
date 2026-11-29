public class CuraPersona extends Prodotto {
    private String fragranza;
    private int capacita;

    public CuraPersona(String nome, int prezzo, String fragranza, int capacita) {
        super(nome, prezzo);
        this.fragranza = fragranza;
        this.capacita = capacita;
        this.aliquota = 22;
    }

    public String getFragranza() {
        return fragranza;
    }

    public int getCapacita() {
        return capacita;
    }

    public int calcolaPrezzoFinale() {
        int percentualeSconto = 0;

        if (capacita < 50) {
            percentualeSconto = 10;
        }
        else if  (capacita > 600) {
            percentualeSconto = 15;
        }
        if (capacita > 1000) {
            percentualeSconto = 25;
        }

        int prezzoDaTogliere = calcolaSconto(percentualeSconto);
        prezzoScontato = prezzo - prezzoDaTogliere;
        int imposta = aliquota / 100 * prezzoScontato;

        return prezzo - prezzoDaTogliere + imposta;
    }

    public boolean puoVolare() {
        return capacita <= 100;
    }

    public String toString() {
        return super.toString() +
                "\nFragranza: " + fragranza +
                "\nCapacita: " + capacita;
    }
}
