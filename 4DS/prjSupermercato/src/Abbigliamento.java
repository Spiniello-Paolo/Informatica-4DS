public class Abbigliamento extends Prodotto {
    private String taglia;
    private String colore;
    private String materiale;

    public Abbigliamento(String nome, int prezzo, String taglia, String colore, String materiale) {
        super(nome, prezzo);
        this.taglia = taglia;
        this.colore = colore;
        this.materiale = materiale;
        this.aliquota = 18;
    }

    public String getTaglia() {
        return taglia;
    }

    public String getColore() {
        return colore;
    }

    public String getMateriale() {
        return materiale;
    }

    int calcolaPrezzoFinale() {
        int percentualeSconto = 0;

        if (taglia.equalsIgnoreCase("M") || taglia.equalsIgnoreCase("L")) {
            percentualeSconto = 5;
        }
        else if (taglia.equalsIgnoreCase("S") || taglia.equalsIgnoreCase("XL")) {
            percentualeSconto = 10;
        }
        else if (taglia.equalsIgnoreCase("XXS") || taglia.equalsIgnoreCase("XXXL")) {
            percentualeSconto = 25;
        }

        int prezzoDaTogliere = calcolaSconto(percentualeSconto);
        prezzoScontato = prezzo - prezzoDaTogliere;
        int imposta = aliquota / 100 * prezzoScontato;

        return prezzo - prezzoDaTogliere + imposta;
    }

    public String qualitaMateriale() {
        if (materiale.equalsIgnoreCase("poliestere")) {
            return "bassa qualita";
        }
        else if (materiale.equalsIgnoreCase("cotone")) {
            return "media qualita";
        }
        else if (materiale.equalsIgnoreCase("cashmere")) {
            return "alta qualita";
        }
        else return "Materiale sconosciuto.";

    }

    public String toString() {
        return super.toString() +
                "\nTaglia: " + taglia +
                "\nColore: " + colore +
                "\nMateriale: " + materiale;
    }
}
