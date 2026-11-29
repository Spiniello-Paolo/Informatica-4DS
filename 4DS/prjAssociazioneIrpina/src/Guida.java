public class Guida {
    private String nome;
    private int tessera;

    public Guida(String nome, int tessera) {
        this.nome = nome;
        this.tessera = tessera;
    }

    public String getNome() {
        return nome;
    }

    public int getTessera() {
        return tessera;
    }

    public String toString() {
        return "nome Guida: " + nome +
                "\nTessera N° " + tessera;
    }
}
