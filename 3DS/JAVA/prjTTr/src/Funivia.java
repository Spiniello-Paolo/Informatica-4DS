public class Funivia extends Linea {
    
    public Funivia(int numeroLinea, String nomeLinea, Fermata[] fermate) {
        super(numeroLinea, nomeLinea, fermate);
    }

    public void salitaPasseggero(CartaAScalare passeggero, java.time.LocalDateTime orario) {
        if (contatorePasseggeri < passeggeri.length) {
            passeggeri[contatorePasseggeri] = passeggero;
            // Funivia follows Urban Rules: single check-in validation without check-out costs
            incassoTotale += passeggeri[contatorePasseggeri].validaUrbano(passeggero.getNumeroPasseggeri(), orario);
            contatorePasseggeri++;
        }
    }

    public void discesaPasseggero(CartaAScalare passeggero) {
        for (int i = 0; i < contatorePasseggeri; i++) {
            if (passeggeri[i] == passeggero) {
                leftShiftFromIdx(i);
                contatorePasseggeri--;
                return;
            }
        }
    }
}
