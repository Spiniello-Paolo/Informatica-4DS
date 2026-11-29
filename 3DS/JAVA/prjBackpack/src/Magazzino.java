public class Magazzino {
    private Oggetto[] oggettiDisponibili;
    private int numeroOggetti;

    public Magazzino(int capacitaMassima) {
        this.oggettiDisponibili = new Oggetto[capacitaMassima];
        this.numeroOggetti = 0;
    }

    public void aggiungiOggetto(Oggetto o) {
        if (numeroOggetti < oggettiDisponibili.length) {
            oggettiDisponibili[numeroOggetti] = o;
            numeroOggetti++;
        }
    }

    public Oggetto[] getOggettiDisponibili() {
        Oggetto[] effettivi = new Oggetto[numeroOggetti];

        for (int i = 0; i < numeroOggetti; i++) {
            effettivi[i] = oggettiDisponibili[i];
        }

        return effettivi;
    }

    @Override
    public String toString() {
        String risultato = "Magazzino: oggetti disponibili = " + numeroOggetti + "\n";
        for (int i = 0; i < numeroOggetti; i++) {
            risultato += "- " + oggettiDisponibili[i].toString() + "\n";
        }
        return risultato;
    }
}
