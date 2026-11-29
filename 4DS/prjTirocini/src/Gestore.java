public class Gestore {
    private Tirocinio[] tirociniDisponibili;
    private int nTirociniDisponibili;
    private Tirocinio[] tirociniAssegnati;
    private int nTirociniAssegnati;
    private Studente[] studenti;
    private int nStudenti;

    public Gestore(Studente[] classe) {
        tirociniDisponibili = new Tirocinio[50];
        tirociniAssegnati = new Tirocinio[50];
        nTirociniDisponibili = 0;
        nTirociniAssegnati = 0;
        nStudenti = 0;

        studenti = new Studente[classe.length];

        for (int i = 0; i < classe.length; ++i) {
            if (classe[i] != null) {
                studenti[nStudenti++] = new Studente(classe[i]);
            }
        }
    }

    public void aggiungiStudente(Studente studente) {
        if (!(nStudenti < studenti.length)) {
            Studente[] studentinew = new Studente[studenti.length * 2];

            for (int i = 0; i < studenti.length; ++i) {
                studentinew[i] = studenti[i];
            }
            studenti = studentinew;
        }

        if (studente != null) {
            studenti[nStudenti++] = new Studente(studente);
        }
    }

    public void aggiungiTirocini(Tirocinio t) {
        if (!(nTirociniDisponibili < tirociniDisponibili.length)) {
            Tirocinio[] tirocini = new Tirocinio[tirociniDisponibili.length * 2];

            for (int i = 0; i < tirociniDisponibili.length; ++i) {
                tirocini[i] = tirociniDisponibili[i];
            }
            tirociniDisponibili = tirocini;
        }

        if (t != null) {
            tirociniDisponibili[nTirociniDisponibili++] = new Tirocinio(t);
        }
    }

    public String visualizzaTirocini() {
        StringBuilder sb = new StringBuilder();

        sb.append("Tirocini Disponibili:\n");
        for (int i = 0; i < nTirociniDisponibili; ++i) {
            sb.append(tirociniDisponibili[i].toString() + "\n");
        }

        sb.append("Tirocini Assegnati:\n");
        for (int i = 0; i < nTirociniAssegnati; ++i) {
            sb.append(tirociniAssegnati[i].toString() + "\n");
        }

        return sb.toString();
    }

    public void assegnaTirocini(Tirocinio tirocinio, Studente studente) {
        if (studente == null || tirocinio == null) return;

        boolean tirocinioTrovato = false, studenteTrovato = false;
        int idxTirocinio = -1, idxStudente = -1;

        int i = 0;
        while ((i < nTirociniDisponibili || i < nStudenti) && !(tirocinioTrovato && studenteTrovato)) {
            if (i < nTirociniDisponibili && tirocinio.equalsTo(tirociniDisponibili[i])) {
                tirocinioTrovato = true;
                idxTirocinio = i;
            }

            if ((i < nStudenti) && studente.equalsTo(studenti[i])) {
                studenteTrovato = true;
                idxStudente = i;
            }

            ++i;
        }

        if (tirocinioTrovato && studenteTrovato) {
            studenti[idxStudente].aggiungiTirocinio(tirociniDisponibili[idxTirocinio]);

            if (!(nTirociniAssegnati < tirociniAssegnati.length)) {
                Tirocinio[] tirocini = new Tirocinio[tirociniAssegnati.length * 2];

                for (int l = 0; l < tirociniAssegnati.length; ++l) {
                    tirocini[l] = tirociniAssegnati[l];
                }
                tirociniAssegnati = tirocini;
            }

            tirociniAssegnati[nTirociniAssegnati++] = tirociniDisponibili[idxTirocinio];

            for (int j = idxTirocinio; j < nTirociniDisponibili - 1; ++j) {
                tirociniDisponibili[j] = tirociniDisponibili[j + 1];
            }

            nTirociniDisponibili--;
            tirociniDisponibili[nTirociniDisponibili] = null;
        }
    }

    public int getNStudenti() {
        return nStudenti;
    }
}
