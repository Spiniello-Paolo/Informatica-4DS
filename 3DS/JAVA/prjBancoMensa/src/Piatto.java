public class Piatto {
    String nome;
    int disponibilita;

    public Piatto(int disponibilita, String nome) {
        if (disponibilita <= 0 || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Piatto non inizializzato.");
        }
        else {
            this.disponibilita = disponibilita;
            this.nome = nome;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getDisponibilita() {
        return disponibilita;
    }

    public void ordina() throws IllegalStateException {
        if (disponibilita == 0) {
            throw new IllegalStateException("Piatto non disponibile.");
        }
        else {
            --disponibilita;
        }
    }

    @Override
    public String toString() {
        return nome + " - " + disponibilita + " porzioni";
    }
}
