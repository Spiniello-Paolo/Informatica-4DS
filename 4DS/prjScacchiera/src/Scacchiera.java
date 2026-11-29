public class Scacchiera {
    private Pedina[][] scacchiera;

    public Scacchiera() {
        scacchiera = new Pedina[8][8];
    }

    public void aggiungiPedina(Pedina pedina) {
        int x = pedina.posizioneX;
        int y = pedina.posizioneY;

        if (x >= 0 && x < 8 && y >= 0 && y < 8) {
            scacchiera[x][y] = pedina;
        }
    }

    public String muoviPedina(int x, int y, int nuovaX, int nuovaY) {
        if (scacchiera[x][y] != null) {
            String risultato = scacchiera[x][y].spostamento(nuovaX, nuovaY);
            if (risultato.equals("Posizione aggiornata")) {
                scacchiera[nuovaX][nuovaY] = scacchiera[x][y];
                scacchiera[x][y] = null;
            }
            return risultato;
        } else {
            return "Nessuna pedina nella posizione specificata";
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (scacchiera[i][j] != null) {
                    sb.append(scacchiera[i][j].rappresentazione).append(" ");
                } else {
                    sb.append(". ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
