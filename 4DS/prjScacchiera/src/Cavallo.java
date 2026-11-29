public class Cavallo extends Pedina {
    public Cavallo(int posizioneX, int posizioneY) {
        super(posizioneX, posizioneY);
        rappresentazione = 'C';
    }

    public String spostamento(int nuovaX, int nuovaY) {
        if (Math.abs(nuovaX - posizioneX) == 2 && Math.abs(nuovaY - posizioneY) == 1 || Math.abs(nuovaX - posizioneX) == 1 && Math.abs(nuovaY - posizioneY) == 2) {
            posizioneX = nuovaX;
            posizioneY = nuovaY;

            return "Posizione aggiornata";
        }
        else return "Posizione non valida";
    }
}
