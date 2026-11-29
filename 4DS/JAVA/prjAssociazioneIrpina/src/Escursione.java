import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Escursione {
    private Guida guida;
    private String nome;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private String attivitaSvolte;
    private Tappa[] tappe;
    private Socio[] soci;
    private int nTappe;
    private int nSoci;
    private int valutazione;
    private int nOreSvolte;

    public Escursione(String nome, LocalDate dataInizio, LocalDate dataFine) {
        this.nome = nome;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.attivitaSvolte = "";
        this.tappe = new Tappa[20];
        this.soci = new Socio[20];
        this.guida = null;
        this.nTappe = 0;
        this.nSoci = 0;
        this.valutazione = 0;
        this.nOreSvolte = 0;
    }

    public String getNome() {
        return nome;
    }

    public String getAttivitaSvolte() {
        return attivitaSvolte;
    }

    public long durataEscursione() {
        return ChronoUnit.DAYS.between(dataInizio, dataFine) + 1;
    }

    public void aggiungiGuida(Guida g) {
        this.guida = g;
    }

    public void aggiungiTappe(Tappa t) {
        this.tappe[this.nTappe++] = t;
    }

    public void aggiungiSocio(Socio s) {
        this.soci[this.nSoci++] = s;
    }

    public int lunghezzaTappe() {
        int totTappe = 0;

        for (int i = 0; i < this.nTappe; ++i) {
            totTappe += tappe[i].getSentieroCollegato().getLunghezza();
        }

        return totTappe;
    }
}
