import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class CartaAScalare {
    private boolean isAnonima;
    private String nominativo;
    private double saldo;
    private double accumuloSconti;
    private int fermataDiSalita;
    private int fermataDiDiscesa;
    private int passeggeriAttuali;
    
    // Variabili per gestire la logica urbana (70/120 min e cap giornaliero)
    private LocalDateTime orarioInizioValiditaUrbana;
    private double spesaUrbanaGiornaliera;
    private double costoBigliettoUrbanoAttuale;

    public CartaAScalare(boolean isAnonima, String nominativo, double saldoIniziale) {
        this.isAnonima = isAnonima;

        if (!this.isAnonima) {
            this.nominativo = nominativo;
        } else {
            this.nominativo = "";
        }

        if (saldoIniziale >= 5.0 && saldoIniziale <= 100.0) {
            this.saldo = saldoIniziale;
        } else {
            this.saldo = 0.0;
        }

        this.accumuloSconti = 0.0;
        this.fermataDiSalita = -1;
        this.fermataDiDiscesa = -1;
        this.passeggeriAttuali = 0;
        
        this.orarioInizioValiditaUrbana = null;
        this.spesaUrbanaGiornaliera = 0.0;
        this.costoBigliettoUrbanoAttuale = 0.0;
    }

    public int getFermataDiDiscesa() {
        return fermataDiDiscesa;
    }

    public int getFermataDiSalita() {
        return fermataDiSalita;
    }

    public double getAccumuloSconti() {
        return accumuloSconti;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNominativo() {
        return nominativo;
    }

    public boolean isAnonima() {
        return isAnonima;
    }

    public int getNumeroPasseggeri() {
        return passeggeriAttuali;
    }

    public void setNumeroPasseggeri(int numeroPasseggeri) {
        this.passeggeriAttuali = numeroPasseggeri;
    }

    public boolean ricarica(double importo) {
        if (importo >= 5.0 && importo <= 100.0 && importo % 5.0 == 0) {
            double bonus = isAnonima ? (accumuloSconti * 0.10) : (accumuloSconti * 0.20);
            this.saldo += importo + bonus;
            this.accumuloSconti = 0.0;
            return true;
        }
        return false;
    }

    public double validaUrbano(int numeroPasseggeri, LocalDateTime orarioValidazione) {
        if (numeroPasseggeri <= 0 || numeroPasseggeri > 6) return 0;

        // Se è un nuovo giorno, reset contatore giornaliero
        if (orarioInizioValiditaUrbana == null || 
            orarioInizioValiditaUrbana.toLocalDate().isBefore(orarioValidazione.toLocalDate())) {
            spesaUrbanaGiornaliera = 0.0;
            orarioInizioValiditaUrbana = orarioValidazione;
            costoBigliettoUrbanoAttuale = 0.0;
        }

        long minutiTrascorsi = ChronoUnit.MINUTES.between(orarioInizioValiditaUrbana, orarioValidazione);

        // Se sono passati più di 120 minuti, il biglietto corrente è scaduto
        if (minutiTrascorsi > 120) {
            orarioInizioValiditaUrbana = orarioValidazione;
            minutiTrascorsi = 0;
            costoBigliettoUrbanoAttuale = 0.0; 
        }

        double quotaAggiuntiva = 0.0;

        if (minutiTrascorsi <= 70) {
            // Entro 70 min il costo complessivo dovuto per questo ticket è 1.10 a persona
            double costoDovuto = 1.10 * numeroPasseggeri;
            if (costoBigliettoUrbanoAttuale < costoDovuto) {
                quotaAggiuntiva = costoDovuto - costoBigliettoUrbanoAttuale;
            }
        } else if (minutiTrascorsi <= 120) {
            // Entro 120 min il costo complessivo dovuto per questo ticket sale a 1.40 a persona
            double costoDovuto = 1.40 * numeroPasseggeri;
            if (costoBigliettoUrbanoAttuale < costoDovuto) {
                quotaAggiuntiva = costoDovuto - costoBigliettoUrbanoAttuale;
            }
        }

        // Verifica il limite giornaliero
        double limiteGiornaliero = 2.80 * numeroPasseggeri;
        if (spesaUrbanaGiornaliera + quotaAggiuntiva > limiteGiornaliero) {
            quotaAggiuntiva = limiteGiornaliero - spesaUrbanaGiornaliera;
        }

        if (quotaAggiuntiva < 0) {
            quotaAggiuntiva = 0; // Per sicurezza
        }

        // Ora scaliamo l'importo calcolato
        if (this.saldo >= quotaAggiuntiva) {
            this.saldo -= quotaAggiuntiva;
            this.accumuloSconti += quotaAggiuntiva;
            this.spesaUrbanaGiornaliera += quotaAggiuntiva;
            this.costoBigliettoUrbanoAttuale += quotaAggiuntiva;
            return quotaAggiuntiva; // Ritorniamo il costo effettivo detratto questa volta
        }

        return 0; // Saldo insufficiente
    }

    public boolean salitaExtraurbana(int fermata, int numeroPasseggeri) {
        if (numeroPasseggeri > 0 && numeroPasseggeri <= 6 && this.saldo >= (3.50 * numeroPasseggeri)) {
            double prelievo = 3.50 * numeroPasseggeri;

            this.saldo -= prelievo;

            this.fermataDiSalita = fermata;
            this.fermataDiDiscesa = -1;
            this.passeggeriAttuali = numeroPasseggeri;

            return true;
        }
        return false;
    }

    public double discesaExtraurbana(int destinazioneId, int fermatePercorse) {
        if (fermataDiSalita != -1 && passeggeriAttuali > 0 && destinazioneId != fermataDiSalita) {
            fermataDiDiscesa = destinazioneId;
            
            // Limit minimum/maximum cost as per regulation using the actual array traversing elements
            double costoSingoloViaggio = Math.min(Math.max(0.50, fermatePercorse * 0.25), 3.50);
            double costoTotaleEffettivo = costoSingoloViaggio * passeggeriAttuali;
            double importoPrelevatoAllInizio = 3.50 * passeggeriAttuali;

            double ammontareDaRiaccreditare = importoPrelevatoAllInizio - costoTotaleEffettivo;

            if (ammontareDaRiaccreditare > 0) {
                saldo += ammontareDaRiaccreditare;
            }

            accumuloSconti += costoTotaleEffettivo;

            fermataDiSalita = -1;
            passeggeriAttuali = 0;
            return costoTotaleEffettivo;
        }
        return 0;
    }
}