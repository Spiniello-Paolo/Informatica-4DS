public class CentroSportivo {
    private CampoTennis[] campi;
    private Prenotazione[] prenotazioni;

    public CentroSportivo() {
        campi = new CampoTennis[5];
        prenotazioni = new Prenotazione[50];
    }

    public void prenotaCampo(int nCampo, int oraInizio, int oraFine, String nome) {
        if (campi[nCampo - 1] != null && campi[nCampo - 1].isLibero(oraInizio)) {
            prenotazioni[Prenotazione.getNumeroPrenotazioni()] = new Prenotazione(nome, oraInizio, oraFine);
            campi[nCampo - 1].riempiSlot(oraInizio, oraFine);
        }
    }

    public void aggiungiCampo(String tipologia, String servizi, int orarioApertura, int orarioChiusura) {
        campi[CampoTennis.getNumeroCampi()] = new CampoTennis(tipologia, servizi, orarioApertura, orarioChiusura);
    }

    public String mostraCampi() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < CampoTennis.getNumeroCampi(); i++) {
            sb.append(campi[i].toString());
        }

        return sb.toString();
    }
}
