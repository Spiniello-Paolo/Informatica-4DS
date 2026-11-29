public class Oggetto {
    private String nome;
    private int peso;
    private int valore;

    public Oggetto(String nome, int peso, int valore) {
        this.nome = nome;
        this.peso = peso;
        this.valore = valore;
    }

    public String getNome() {
        return nome;
    }

    public int getPeso() {
        return peso;
    }

    public int getValore() {
        return valore;
    }

    @Override
    public String toString() {
        return nome + " (peso: " + peso + ", valore: " + valore + ")";
    }
}
