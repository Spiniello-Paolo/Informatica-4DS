import java.util.Random;

public class Morra {
    private Giocatore p1;
    private Giocatore p2;
    private Simbolo[] simboli;

    public Morra(Giocatore p1, Giocatore p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.simboli = new Simbolo[3];

        simboli[0] = new Simbolo("carta", 3);
        simboli[1] = new Simbolo("forbice", 2);
        simboli[2] = new Simbolo("sasso", 1);
    }

    private Simbolo randomSimbolo() {
        Random rand = new Random();
        int idx = rand.nextInt(3);

        return simboli[idx];
    }

    private Giocatore maxPunteggioSimbolo(Giocatore p1, Giocatore p2) {
        if (p1.getPunteggioSimbolo() >= p2.getPunteggioSimbolo()) {
            return p1;
        }
        return p2;
    }

    private Giocatore minPunteggioSimbolo(Giocatore p1, Giocatore p2) {
        if (p1.getPunteggioSimbolo() <= p2.getPunteggioSimbolo()) {
            return p1;
        }
        return p2;
    }

    public String simulazione(int turni) {
        StringBuilder sb = new StringBuilder();

        p1.resetPunteggio();
        p2.resetPunteggio();

        for (int i = 0; i < turni; ++i) {
            sb.append("\nTurno N°" + (i + 1) + "\n");

            p1.setSimbolo(randomSimbolo());
            p2.setSimbolo(randomSimbolo());
            sb.append("G1: " + p1.getSimbolo().getNome() + "    G2: " + p2.getSimbolo().getNome() + "\n");

            int delta = maxPunteggioSimbolo(p1, p2).getPunteggioSimbolo() - minPunteggioSimbolo(p1, p2).getPunteggioSimbolo();

            if (delta == 0) {
                sb.append("Pareggio +0 entrambi\n");
                continue;
            }

            if (delta > 1) {
                sb.append("Vince carta +3 " + maxPunteggioSimbolo(p1, p2).getNome() + "\n");
                maxPunteggioSimbolo(p1, p2).setPunteggio(maxPunteggioSimbolo(p1, p2).getPunteggio() + 3);
            }
            else if (delta > 0) {
                if (maxPunteggioSimbolo(p1, p2).getPunteggioSimbolo() == 3) {
                    sb.append("Vince forbice +2 " + minPunteggioSimbolo(p1, p2).getNome() + "\n");
                    minPunteggioSimbolo(p1, p2).setPunteggio(minPunteggioSimbolo(p1, p2).getPunteggio() + 2);
                }
                else if (maxPunteggioSimbolo(p1, p2).getPunteggioSimbolo() == 2) {
                    sb.append("Vince sasso +1 " + minPunteggioSimbolo(p1, p2).getNome() + "\n");
                    minPunteggioSimbolo(p1, p2).setPunteggio(minPunteggioSimbolo(p1, p2).getPunteggio() + 1);
                }
            }
        }
        sb.append("\nTotale punti: \nG1: " + p1.getPunteggio() + "\nG2: " + p2.getPunteggio() + "\n");

        if (p1.getPunteggio() > p2.getPunteggio()) {
            sb.append("\nVince la simulazione G1!\n");
            p1.setNVittorie(p1.getNVittorie() + 1);
        }
        else if (p1.getPunteggio() < p2.getPunteggio()) {
            sb.append("\nVince la simulazione G2!\n");
            p2.setNVittorie(p2.getNVittorie() + 1);
        }
        else sb.append("La simulazione finisce in parità.");

        return sb.toString();
    }

    public String statisticheGiocatori() {
        return "Giocatore 1: " + p1.getNome() +
                "\n  Vittorie: " + p1.getNVittorie() +
                "\n Giocatore 2: " + p2.getNome() +
                "\n Vittorie: " + p2.getNVittorie();

    }
}
