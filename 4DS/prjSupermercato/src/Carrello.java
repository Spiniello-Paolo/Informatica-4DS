import java.time.LocalDate;

public class Carrello {
    private Prodotto[] prodotti;
    private int nProdotti;
    private LocalDate data;

    public Carrello() {
        prodotti = new Prodotto[100];
        nProdotti = 0;
        data = LocalDate.now();
    }

    public String aggiungiProdotto(Prodotto prodotto) {
        if (nProdotti < prodotti.length) {
            prodotti[nProdotti++] = prodotto;
            return "Prodotto aggiunto.";
        }
        else {
            return "ERRORE: il carrello è pieno.";
        }
    }

    private int calcolaPrezzoTotale() {
        int prezzoFinale = 0;

        for (int i = 0; i < nProdotti; ++i) {
            if (prodotti[i] instanceof Alimentari a) {
                prezzoFinale += a.calcolaPrezzoFinale(data);
            }
            else if (prodotti[i] instanceof Abbigliamento a) {
                prezzoFinale += a.calcolaPrezzoFinale();
            }
            else if (prodotti[i] instanceof CuraPersona c) {
                prezzoFinale += c.calcolaPrezzoFinale();
            }
            else {
                prezzoFinale += prodotti[i].calcolaPrezzoFinale(0);
            }
        }

        return prezzoFinale;
    }

    public String salvaCSV() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < nProdotti; ++i) {
            sb.append(prodotti[i].getNome()).append(",");
            sb.append(prodotti[i].getCodice()).append(",");
            sb.append(prodotti[i].getPrezzo()).append(",");
            sb.append(prodotti[i].getAliquota()).append("\n");
        }

        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        double spesa = calcolaPrezzoTotale() / 100.0;
        int riga = 25;

        for (int i = 0; i < nProdotti; ++i) {
            String codice = prodotti[i].getCodice();
            double prezzoEur = prodotti[i].getPrezzoScontato() / 100.0;

            int spaziPrezzo = riga - codice.length();
            sb.append(codice).append(String.format("%" + spaziPrezzo + ".2f\n", prezzoEur));
        }
        sb.append(String.format("Totale:%" + (riga - 7) + ".2f\n", spesa));

        return sb.toString();
    }
}
