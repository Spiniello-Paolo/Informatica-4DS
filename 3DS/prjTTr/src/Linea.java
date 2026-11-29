public abstract class Linea {
    protected int numeroLinea;
    protected String nomeLinea;
    protected Fermata[] fermate;
    protected CartaAScalare[] passeggeri;
    protected int contatorePasseggeri;
    protected double incassoTotale;

    public Linea(int numeroLinea, String nomeLinea, Fermata[] fermate) {
        this.numeroLinea = numeroLinea;
        this.nomeLinea = nomeLinea;
        this.fermate = fermate;
        this.passeggeri = new CartaAScalare[100];
        this.contatorePasseggeri = 0;
        this.incassoTotale = 0;
    }

    public int getNumeroLinea() {
        return numeroLinea;
    }

    public String getNomeLinea() {
        return nomeLinea;
    }

    public Fermata[] getFermate() {
        return fermate;
    }

    public int getPasseggeriAttuali() {
        return contatorePasseggeri;
    }

    public double getIncassoTotale() {
        return incassoTotale;
    }

    protected void leftShiftFromIdx(int idx) {
        for (int i = idx; i < contatorePasseggeri - 1; i++) {
            passeggeri[i] = passeggeri[i + 1];
        }
        passeggeri[contatorePasseggeri - 1] = null;
    }

    public void stampaFermate() {
        System.out.println("Fermate Linea " + numeroLinea + " - " + nomeLinea + ":");
        for (Fermata f : fermate) {
            System.out.println("  " + f.toString());
        }
    }
}
