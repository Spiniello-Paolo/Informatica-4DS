public class Hangar {
    private Aereomobile[] aereomobili;
    private int nAereiPresenti;
    private int nAereiTotali;

    public Hangar(Aereomobile[] aereomobili, int nAereiPresenti, int nAereiTotali) {
        this.aereomobili = aereomobili;
        this.nAereiPresenti = nAereiPresenti;
        this.nAereiTotali = nAereiTotali;
    }

    public Hangar(int nAereiTotali) {
        this.nAereiTotali = nAereiTotali;
        this.nAereiPresenti = 0;
        this.aereomobili = new Aereomobile[nAereiTotali];
    }

    public int getNAereiPresenti() {
        return nAereiPresenti;
    }

    public int getNAereiTotali() {
        return nAereiTotali;
    }

    public void aggiungiAereomobile(Aereomobile aereomobile) {
        aereomobili[this.nAereiPresenti++] = aereomobile;
    }

    private void leftShift(Aereomobile[] aereomobili, int idx) {
        for (int i = idx; i < nAereiPresenti - 1; ++i) {
            aereomobili[i] = aereomobili[i + 1];
        }
    }

    public void rimuoviAereomobile(Aereomobile aereomobile) {
        for (int i = 0; i < this.nAereiPresenti; ++i) {
            if (this.aereomobili[i].getCodice().equalsIgnoreCase(aereomobile.getCodice())) {
                leftShift(aereomobili, i);
                break;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Hangar\nN° parcheggi: ").append(nAereiTotali).append("\nN° parcheggi occupati: ").append(nAereiPresenti).append("\n");

        for (int i = 0; i < this.nAereiPresenti; ++i) {
            sb.append(this.aereomobili[i].toString()).append("\n");
        }

        return sb.toString();
    }
}
