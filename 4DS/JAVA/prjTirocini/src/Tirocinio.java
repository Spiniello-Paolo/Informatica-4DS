import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Tirocinio {
    private Azienda azienda;
    private String dataInizio;
    private String dataFine;
    private int nOrePreviste;
    private int nOreEffettuate;
    private String attivitaSvolte;
    private int valutazione;

    public Tirocinio(Azienda azienda, String dataInizio, String dataFine, int nOrePreviste) {
        this.azienda = azienda;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.nOrePreviste = nOrePreviste;
        this.nOreEffettuate = 0;
        this.attivitaSvolte = "";
        this.valutazione = 0;
    }

    public Tirocinio(Tirocinio tirocinio) {
        this.azienda = tirocinio.azienda;
        this.dataInizio = tirocinio.dataInizio;
        this.dataFine = tirocinio.dataFine;
        this.nOrePreviste = tirocinio.nOrePreviste;
        this.nOreEffettuate = tirocinio.nOreEffettuate;
        this.attivitaSvolte = tirocinio.attivitaSvolte;
        this.valutazione = tirocinio.valutazione;
    }

    public void aggiungiOre(int oreSvolte) {
        this.nOreEffettuate += oreSvolte;
    }

    public void aggiungiAttivita(String attivitaSvolta) {
        this.attivitaSvolte += attivitaSvolta + "; ";
    }

    public int getOreEffettuate() {
        return nOreEffettuate;
    }

    public int getnOrePreviste() {
        return nOrePreviste;
    }

    public String getAttivitaSvolte() {
        return attivitaSvolte;
    }

    public int getValutazione() {
        return valutazione;
    }

    public void setValutazione(int valutazione) {
        this.valutazione = valutazione;
    }

    public long getDurata() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate dataInizioForm = LocalDate.parse(dataInizio, formatter);
        LocalDate dataFineForm = LocalDate.parse(dataFine, formatter);

        return ChronoUnit.DAYS.between(dataInizioForm, dataFineForm);
    }

    public Azienda getAzienda() {
        return azienda;
    }

    public boolean equalsTo(Tirocinio tirocinio) {
        return this.azienda.getNome().equalsIgnoreCase(tirocinio.azienda.getNome()) &&
                this.dataInizio.equalsIgnoreCase(tirocinio.dataInizio) &&
                this.dataFine.equalsIgnoreCase(tirocinio.dataFine) &&
                this.nOrePreviste == tirocinio.nOrePreviste;
    }

    public String toString() {
        return "Azienda --> " + azienda.getNome() +
                "\nData inizio --> " + dataInizio +
                "\nData fine --> " + dataFine +
                "\nDurata --> " + getDurata() +
                "\nOre --> " + nOreEffettuate + "/" + nOrePreviste +
                "\nAttivita --> " + attivitaSvolte +
                "\nValutazione --> " + valutazione;
    }
}
