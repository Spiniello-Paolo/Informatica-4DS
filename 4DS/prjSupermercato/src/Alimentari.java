import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alimentari extends Prodotto {
    private LocalDate scadenza;
    private int categoriaAlimentare;

    public Alimentari(String nome, int prezzo, LocalDate scadenza, int categoriaAlimentare) {
        super(nome, prezzo);
        this.scadenza = scadenza;
        this.categoriaAlimentare = categoriaAlimentare;
        this.aliquota = 4;
    }

    public LocalDate getScadenza() {
        return scadenza;
    }

    public int getCategoriaAlimentare() {
        return categoriaAlimentare;
    }


    public int calcolaPrezzoFinale(LocalDate dataAttuale) {
        long giorniAllaScadenza = ChronoUnit.DAYS.between(dataAttuale, scadenza);
        int percentualeSconto = 0;

        if (giorniAllaScadenza == 1) {
            percentualeSconto = 50;
        }
        else if (giorniAllaScadenza == 2) {
            percentualeSconto = 25;
        }
        else if (giorniAllaScadenza <= 5) {
            percentualeSconto = 15;
        }
        else if (giorniAllaScadenza <= 10) {
            percentualeSconto = 5;
        }

        int prezzoDaTogliere = calcolaSconto(percentualeSconto);
        prezzoScontato = prezzo - prezzoDaTogliere;
        int imposta = aliquota / 100 * prezzoScontato;

        return prezzo - prezzoDaTogliere + imposta;
    }

    public String isSano() {
        if (categoriaAlimentare <= 0) {
            return "Non sano";
        }
        else {
            return "Sano";
        }
    }

    public String toString() {
        return super.toString() +
                "\nScadenza " + scadenza.toString() +
                "\nCategoria Alimentare: " + categoriaAlimentare;
    }
}
