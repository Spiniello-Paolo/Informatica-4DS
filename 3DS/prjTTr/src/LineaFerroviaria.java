public class LineaFerroviaria extends LineaExtraUrbana {

    public LineaFerroviaria(int numeroLinea, String nomeLinea, Fermata[] fermate) {
        super(numeroLinea, nomeLinea, fermate);
    }
    
    // LineaFerroviaria has the same boarding and ticketing logic as ExtraUrbana 
    // within the provincial Trento domain. 
    // If further logic is needed for trains specifically, it will be added here.
    
    // We override print to distinguish
    @Override
    public void stampaFermate() {
        System.out.println("Stazioni Ferrovia " + numeroLinea + " - " + nomeLinea + ":");
        for (Fermata f : fermate) {
            System.out.println("  [Treno] " + f.toString());
        }
    }
}
