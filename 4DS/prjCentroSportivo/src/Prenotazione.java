public class Prenotazione {
    private String nome;
    private int oraInizio;
    private int oraFine;
    private static int nPrenotazioni = 0;

    public Prenotazione(String nome, int oraInizio, int oraFine) {
        nPrenotazioni++;
        this.nome = nome;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
    }

    public static int getNumeroPrenotazioni() {
        return nPrenotazioni;
    }
}
