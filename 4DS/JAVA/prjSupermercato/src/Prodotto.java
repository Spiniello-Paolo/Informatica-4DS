public class Prodotto {
    protected String nome;
    protected String codice;
    protected int prezzo;
    protected int prezzoScontato;
    protected int aliquota;

    public Prodotto(String nome, int prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.prezzoScontato = prezzo;
        this.aliquota = 10;

        codice = "";
        for (int i = 0; i < nome.length(); ++i) {
            char c = nome.toUpperCase().charAt(i);

            if (c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {
                codice += c;
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCodice() {
        return codice;
    }

    public int getPrezzo() {
        return prezzo;
    }

    public int getPrezzoScontato() {
        return prezzoScontato;
    }

    public int getAliquota() {
        return aliquota;
    }

    protected int calcolaSconto(int percentuale) {
        return percentuale / 100 * prezzo;
    }

    public int calcolaPrezzoFinale(int percentuale) {
        int prezzoDaTogliere = calcolaSconto(percentuale);
        prezzoScontato = prezzo - prezzoDaTogliere;
        int imposta = aliquota / 100 * prezzoScontato;

        return prezzo - prezzoDaTogliere + imposta;
    }

    public String toString() {
        return "Nome prodotto: " + nome +
                "\nCodice: " + codice +
                "\nPrezzo: " + prezzo;
    }
}
