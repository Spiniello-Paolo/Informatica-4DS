public class Tappa {
    private Sentiero sentieroCollegato;
    private Rifugio rifugioCollegato;
    private String nome;
    private int nOrePianificate;

    public Tappa(Sentiero sentieroCollegato, Rifugio rifugioCollegato, String nome, int nOrePianificate) {
        this.sentieroCollegato = sentieroCollegato;
        this.rifugioCollegato = rifugioCollegato;
        this.nome = nome;
        this.nOrePianificate = nOrePianificate;
    }

    public Sentiero getSentieroCollegato() {
        return sentieroCollegato;
    }

    public Rifugio getRifugioCollegato() {
        return rifugioCollegato;
    }

    public String getNome() {
        return nome;
    }

    public int getNOrePianificate() {
        return nOrePianificate;
    }

    public String toString() {
        return "Tappa " + nome +
                "\n" + sentieroCollegato.toString() +
                "\ncollegato con " + rifugioCollegato.toString() +
                "\n nOrePianificate: " + nOrePianificate;
    }
}
