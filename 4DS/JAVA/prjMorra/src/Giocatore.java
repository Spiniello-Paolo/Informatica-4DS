public class Giocatore {
    private String nome;
    private int nVittorie;
    private int punteggio;
    private Simbolo simbolo;

    public Giocatore(String nome) {
        this.nome = nome;
        this.nVittorie = 0;
        this.punteggio = 0;
        this.simbolo = null;
    }

    public int getNVittorie() {
        return nVittorie;
    }

    public void setNVittorie(int nVittorie) {
        this.nVittorie = nVittorie;
    }

    public int getPunteggioSimbolo() {
        return simbolo.getPunteggioVittoria();
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        this.punteggio = punteggio;
    }

    public Simbolo getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(Simbolo simbolo) {
        this.simbolo = simbolo;
    }

    public String getNome() {
        return nome;
    }

    public void resetPunteggio() {
        this.punteggio = 0;
    }
}
