public class Rifugio {
    private String nome;
    private int quota;
    private int postiLetto;

    public Rifugio(String nome, int quota, int postiLetto) {
        this.nome = nome;
        this.quota = quota;
        this.postiLetto = postiLetto;
    }

    public String getNome() {
        return nome;
    }

    public int getQuota() {
        return quota;
    }
    public int getPostiLetto() {
        return postiLetto;
    }

    public String toString() {
        return "Rifugio " + nome +
                "\nquota: " + quota +
                " s.l.m.\nPosti letto: " + postiLetto;
    }
}
