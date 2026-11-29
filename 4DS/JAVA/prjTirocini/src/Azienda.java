public class Azienda {
    private String nome;
    private String contatti;

    public Azienda(String nome, String contatti) {
        this.nome = nome;
        this.contatti = contatti;
    }

    public Azienda(Azienda azienda) {
        this.nome = azienda.nome;
        this.contatti = azienda.contatti;
    }

    public String getContatti() {
        return contatti;
    }

    public String getNome() {
        return nome;
    }

    public void aggiungiValutazione(Tirocinio tirocinio, int valutazione) {
        if (tirocinio.getAzienda().getNome().equalsIgnoreCase(this.nome)) {
            tirocinio.setValutazione(valutazione);
        }
    }
}
