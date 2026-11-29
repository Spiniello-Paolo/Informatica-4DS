public class Studente {
    private String nome;
    private String cognome;
    private Tirocinio[] tirociniSvolti;
    private int nTirociniSvolti;

    public Studente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.tirociniSvolti = new Tirocinio[5];
        this.nTirociniSvolti = 0;
    }

    public Studente(Studente studente) {
        this.nome = studente.nome;
        this.cognome = studente.cognome;

        this.tirociniSvolti = new Tirocinio[studente.tirociniSvolti.length];
        for (int i = 0; i < studente.tirociniSvolti.length; ++i) {
            this.tirociniSvolti[i] = studente.tirociniSvolti[i];
        }

        this.nTirociniSvolti = studente.nTirociniSvolti;
    }

    public void aggiungiTirocinio(Tirocinio t) {
        if (!(nTirociniSvolti < tirociniSvolti.length)) {
            Tirocinio[] tirocini = new Tirocinio[tirociniSvolti.length * 2];

            for (int i = 0; i < tirociniSvolti.length; ++i) {
                tirocini[i] = tirociniSvolti[i];
            }
            tirociniSvolti = tirocini;
        }

        tirociniSvolti[nTirociniSvolti++] = t;
    }

    public int getOreSvolte() {
        int oreSvolte = 0;
        for (int i = 0; i < nTirociniSvolti; ++i) {
            if (tirociniSvolti[i] != null) {
                oreSvolte += tirociniSvolti[i].getOreEffettuate();
            }
        }

        return oreSvolte;
    }

    public int getOrePreviste() {
        int orePreviste = 0;
        for (int i = 0; i < nTirociniSvolti; ++i) {
            if (tirociniSvolti[i] != null) {
                orePreviste += tirociniSvolti[i].getnOrePreviste();
            }
        }

        return orePreviste;
    }

    public boolean equalsTo(Studente studente) {
        return this.nome.equalsIgnoreCase(studente.nome) &&
                this.cognome.equalsIgnoreCase(studente.cognome);
    }
}
