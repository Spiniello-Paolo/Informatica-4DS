import java.time.LocalDateTime;

public class LineaUrbana extends Linea {

    public LineaUrbana(int numeroLinea, String nomeLinea, Fermata[] fermate) {
        super(numeroLinea, nomeLinea, fermate);
    }

    public void salitaPasseggero(CartaAScalare passeggero, LocalDateTime orario) {
        if (contatorePasseggeri < passeggeri.length) {
            passeggeri[contatorePasseggeri] = passeggero;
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
