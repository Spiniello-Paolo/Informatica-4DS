public class Pedone extends Pedina{
    public Pedone(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'P';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if ((nuovaX == posizioneX && nuovaY == posizioneY + 1) || (nuovaY == posizioneY + 1 && (nuovaX == posizioneX + 1 || nuovaX == posizioneX - 1))) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
