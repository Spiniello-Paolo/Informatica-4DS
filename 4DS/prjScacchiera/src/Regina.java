public class Regina extends Pedina {
    public Regina(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'Q';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if ((nuovaX - posizioneX == nuovaY - posizioneY) || (posizioneY == nuovaY && posizioneX != nuovaX || posizioneY != nuovaY && posizioneX == nuovaX)) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
