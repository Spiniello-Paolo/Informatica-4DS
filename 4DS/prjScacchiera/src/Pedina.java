public abstract class Pedina {
    protected int posizioneX;
    protected int posizioneY;
    protected char rappresentazione;

    public Pedina(int posizioneX, int posizioneY) {
        this.posizioneX = posizioneX;
        this.posizioneY = posizioneY;
        rappresentazione = ' ';
    }

    public abstract String spostamento(int nuovaX, int nuovaY);

    public String toString() {
        return "Pedina: " + rappresentazione +
                "PosX: " + posizioneX + " PosY: " + posizioneY;
    }
}
