public class CampoTennis {
    private final int numero;
    private static int numeroCampi = 0;
    private final String tipologia;
    private final String servizi;
    private int orarioApertura;
    private int orarioChiusura;
    private boolean[] slotOrari;

    public CampoTennis(String tipologia, String servizi, int orarioApertura, int orarioChiusura) {
        numeroCampi++;
        this.numero = numeroCampi;
        this.tipologia = tipologia;
        this.servizi = servizi;
        this.orarioApertura = orarioApertura;
        this.orarioChiusura = orarioChiusura;
        slotOrari = new boolean[this.orarioChiusura - this.orarioApertura];

        for (int i = 0; i < slotOrari.length; ++i) {
            slotOrari[i] = false;
        }
    }

    public static int getNumeroCampi() {
        return numeroCampi;
    }

    public boolean isLibero(int oraInizio) {
        return !(slotOrari[oraInizio - this.orarioApertura]);
    }

    public void riempiSlot(int oraInizio, int oraFine) {
        for (int i = oraInizio - this.orarioApertura; i < oraFine - this.orarioApertura; ++i) {
            slotOrari[i] = true;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < slotOrari.length; ++i) {
            String prenotato = (slotOrari[i]) ? "Prenotato" : "Disponibile";
            sb.append((orarioApertura + i)).append(" - ").append(orarioApertura + i + 1);
            sb.append(" --> ").append(prenotato).append("\n");
        }

        return "Campo numero: " + this.numero +
                "\nTipologia: " + this.tipologia +
                "\nServizi disponibili: " + this.servizi +
                "\nTabella prenotazioni:\n" + sb.toString();
    }
}
