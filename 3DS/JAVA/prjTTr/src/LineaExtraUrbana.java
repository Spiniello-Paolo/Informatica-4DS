public class LineaExtraUrbana extends Linea {

    public LineaExtraUrbana(int numeroLinea, String nomeLinea, Fermata[] fermate) {
        super(numeroLinea, nomeLinea, fermate);
    }

    // Helper method to find Stop Index
    public int getFermataIndexById(int fermataId) {
        for (int i = 0; i < fermate.length; i++) {
            if (fermate[i].getId() == fermataId) {
                return i;
            }
        }
        return -1; // Not found on this line
    }

    public void salitaPasseggero(CartaAScalare passeggero, int fermataId) {
        if (contatorePasseggeri < passeggeri.length) {
            if (passeggero.salitaExtraurbana(fermataId, passeggero.getNumeroPasseggeri())) {
                passeggeri[contatorePasseggeri] = passeggero;
                contatorePasseggeri++;
            }
        }
    }

    public void discesaPasseggero(CartaAScalare passeggero, int fermataId) {
        for (int i = 0; i < contatorePasseggeri; i++) {
            if (passeggeri[i] == passeggero) {
                
                int startIdx = getFermataIndexById(passeggero.getFermataDiSalita());
                int destIdx = getFermataIndexById(fermataId);
                
                // If a valid traversal exists on this specific line routing
                if (startIdx != -1 && destIdx != -1) {
                   int fermatePercorse = Math.abs(destIdx - startIdx);
                   double importoPagato = passeggero.discesaExtraurbana(fermataId, fermatePercorse);
                   incassoTotale += importoPagato;
                } else {
                   // Fallback generic cost if stops are mismatched
                   double importoPagato = passeggero.discesaExtraurbana(fermataId, 1);
                   incassoTotale += importoPagato;
                }

                leftShiftFromIdx(i);
                contatorePasseggeri--;
                return;
            }
        }
    }
}
