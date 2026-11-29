public class Torre extends Pedina{
    public Torre(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'T';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if (posizioneY == nuovaY && posizioneX != nuovaX || posizioneY != nuovaY && posizioneX == nuovaX) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
