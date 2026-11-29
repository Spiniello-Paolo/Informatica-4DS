public class AssociazioneAlpina {
    private Escursione[] escursioni;
    private Guida[] guide;
    private Socio[] soci;
    private Tappa[] tappe;
    private Sentiero[] sentieri;
    private Rifugio[] rifugi;
    private int nEscursioni;
    private int nGuide;
    private int nSoci;
    private int nTappe;
    private int nSentieri;
    private int nRifugi;

    public AssociazioneAlpina() {
        escursioni = new Escursione[5];
        guide = new Guida[5];
        soci = new Socio[50];
        tappe = new Tappa[40];
        sentieri = new Sentiero[40];
        rifugi = new Rifugio[40];
        nEscursioni = 0;
        nGuide = 0;
        nSoci = 0;
        nTappe = 0;
        nSentieri = 0;
        nRifugi = 0;
    }

    public void inserisciEscursione(Escursione escursione) {
        escursioni[nEscursioni++] = escursione;
    }

    public void inserisciGuide(Guida guida) {
        guide[nGuide++] = guida;
    }

    public void inserisciSocio(Socio socio) {
        soci[nSoci++] = socio;
    }

    public void inserisciTappe(Tappa tappa) {
        tappe[nTappe++] = tappa;
    }

    public void inserisciSentiero(Sentiero sentiero) {
        sentieri[nSentieri++] = sentiero;
    }

    public void inserisciRifugio(Rifugio rifugio) {
        rifugi[nRifugi++] = rifugio;
    }

    public void
}
