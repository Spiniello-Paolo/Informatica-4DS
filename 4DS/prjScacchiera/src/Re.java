public class Re extends Pedina {
    public Re(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'K';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if ((nuovaX == posizioneX + 1 || nuovaX == posizioneX - 1 || nuovaX == posizioneX) && (nuovaY == posizioneY + 1 || nuovaY == posizioneY - 1 || nuovaY == posizioneY)) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
