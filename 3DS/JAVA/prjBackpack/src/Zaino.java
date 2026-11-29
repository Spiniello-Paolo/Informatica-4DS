public class Zaino {
    private int capacita;
    private Oggetto[] oggettiContenuti;
    private int numeroOggetti;

    public Zaino(int capacita, int capacitaMassimaOggetti) {
        this.capacita = capacita;
        this.oggettiContenuti = new Oggetto[capacitaMassimaOggetti];
        this.numeroOggetti = 0;
    }

    public int getCapacita() {
        return capacita;
    }

    public Oggetto[] getOggettiContenuti() {
        Oggetto[] effettivi = new Oggetto[numeroOggetti];

        for (int i = 0; i < numeroOggetti; i++) {
            effettivi[i] = oggettiContenuti[i];
        }

        return effettivi;
    }

    public void aggiungiOggetto(Oggetto o) {
        if (numeroOggetti < oggettiContenuti.length) {
            oggettiContenuti[numeroOggetti] = o;
            numeroOggetti++;
        }
    }

    @Override
    public String toString() {
        String risultato = "Zaino: capacita=" + capacita + ", oggetti= ";

        for (int i = 0; i < numeroOggetti; i++) {
            risultato += "\n - " + oggettiContenuti[i].getNome();
        }

        return risultato;
    }

    public static Zaino ottimizzaZaino(int capacitaMassima, Oggetto[] disponibili) {
        int n = disponibili.length;
        Zaino migliorZaino = new Zaino(capacitaMassima, 0);
        int maxValore = -1;

        // Simuliamo le combinazioni usando un array di boolean.
        // Un contatore in base 2 con array booleano per iterare tutte le combinazioni
        boolean[] inZaino = new boolean[n];
        boolean finito = false;

        while (!finito) {
            // 1. Calcolo del valore e del peso per la combinazione corrente
            int pesoCorrente = 0;
            int valoreCorrente = 0;
            int countContenuti = 0;

            for (int i = 0; i < n; i++) {
                if (inZaino[i]) {
                    pesoCorrente += disponibili[i].getPeso();
                    valoreCorrente += disponibili[i].getValore();
                    countContenuti++;
                }
            }

            // 2. Controllo se è la combinazione migliore trovata finora
            if (pesoCorrente <= capacitaMassima && valoreCorrente > maxValore) {
                maxValore = valoreCorrente;
                migliorZaino = new Zaino(capacitaMassima, countContenuti);
                for (int i = 0; i < n; i++) {
                    if (inZaino[i]) {
                        migliorZaino.aggiungiOggetto(disponibili[i]);
                    }
                }
            }

            // 3. Incremento del "contatore" booleano per trovare la prossima combinazione
            int idx = 0;

            while (idx < n && inZaino[idx]) {
                inZaino[idx] = false;
                idx++;
            }

            if (idx == n) {
                finito = true; // Abbiamo esaurito le combinazioni (tutti true -> tornano tutti false ed i
                               // arriva a n)
            } else {
                inZaino[idx] = true;
            }
        }

        return migliorZaino;
    }
}
