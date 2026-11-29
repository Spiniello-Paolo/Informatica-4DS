import java.util.ArrayList;
import java.util.List;

public class ReteTrasporti {
    private List<Linea> lineeUrbane = new ArrayList<>();
    private List<Linea> lineeExtraUrbane = new ArrayList<>();
    private List<LineaFerroviaria> ferrovie = new ArrayList<>();
    private Funivia funiviaSardagna;

    public ReteTrasporti() {
        inizializzaUrbano();
        inizializzaExtraUrbano();
        inizializzaFerrovieEFunivie();
    }

    private void inizializzaUrbano() {
        // --- TRENTO ---
        // Genera 19 linee urbane
        for (int num = 1; num <= 19; num++) {
            if (num == 8) {
                // Specific line 8 - Mattarello (Starting from fermata 3 as requested)
                Fermata[] fermateL8 = new Fermata[]{
                    new Fermata(3, "Mattarello Piazza"),
                    new Fermata(4, "Mattarello S.Leonardo"),
                    new Fermata(5, "Lidorno"),
                    new Fermata(6, "Trento Sud"),
                    new Fermata(7, "Ospedale S.Chiara"),
                    new Fermata(8, "Piazza Fiera"),
                    new Fermata(9, "Trento FS"), // Usiamo Trento FS come Hub Mappa Principale Interscambio
                    new Fermata(10, "Via Romagnosi")
                };
                lineeUrbane.add(new LineaUrbana(8, "Mattarello - FS", fermateL8));
            } else {
                // Mock other Trento urban lines passing through hub
                lineeUrbane.add(creaLineaGenerica(num, "Urbano Trento Linea " + num, true));
            }
        }

        // --- ALTRI BACINI URBANI --- (just stubbing 1 example each to populate the system)
        lineeUrbane.add(creaLineaGenerica(101, "Urbano Rovereto", true));
        lineeUrbane.add(creaLineaGenerica(201, "Urbano Pergine", true));
        lineeUrbane.add(creaLineaGenerica(301, "Urbano Alto Garda (Riva)", true));
    }

    private void inizializzaExtraUrbano() {
        // 5 Bacini Extraurbani, 5 Linee ciascuno
        String[] bacini = {
            "Val di Cembra / Cavalese / Civezzano",
            "Valle dei Laghi / Alto Garda / Giudicarie",
            "Rovereto e Vallagarina",
            "Valsugana / Pergine / Pine",
            "Val di Fiemme e Fassa"
        };

        int idLineaBase = 1000;
        for (String bacino : bacini) {
            for (int i = 1; i <= 5; i++) {
                int id = idLineaBase + i;
                lineeExtraUrbane.add(creaLineaGenerica(id, "Extraurbano [" + bacino + "] - Tratta " + i, false));
            }
            idLineaBase += 100;
        }
    }

    private void inizializzaFerrovieEFunivie() {
        // FTM (Trento - Male)
        Fermata[] fermateFTM = new Fermata[]{
            new Fermata(1, "Trento FS"), new Fermata(2, "Lavis FTM"), // Trento FS serve da interscambio geografico univoco
            new Fermata(3, "Mezzolombardo"), new Fermata(4, "Cles"),
            new Fermata(5, "Male"), new Fermata(6, "Mezzana")
        };
        ferrovie.add(new LineaFerroviaria(1, "FTM (Trento-Male-Mezzana)", fermateFTM));

        // Brennero
        Fermata[] fermateBrennero = new Fermata[]{
            new Fermata(10, "Borghetto"), new Fermata(11, "Ala"),
            new Fermata(12, "Rovereto"), new Fermata(13, "Trento FS"),
            new Fermata(14, "Mezzocorona"), new Fermata(15, "Ora")
        };
        ferrovie.add(new LineaFerroviaria(2, "Ferrovia del Brennero", fermateBrennero));

        // Valsugana
        Fermata[] fermateValsugana = new Fermata[]{
            new Fermata(20, "Trento FS"), new Fermata(21, "Pergine"),
            new Fermata(22, "Levico Terme"), new Fermata(23, "Borgo Valsugana"),
            new Fermata(24, "Primolano")
        };
        ferrovie.add(new LineaFerroviaria(3, "Ferrovia della Valsugana", fermateValsugana));

        // Funivia
        Fermata[] fermateFunivia = new Fermata[]{
            new Fermata(1, "Trento FS"), new Fermata(2, "Sardagna")
        };
        funiviaSardagna = new Funivia(1, "Funivia Trento-Sardagna", fermateFunivia);
    }

    // Helper to mock lines connected to Hub
    private Linea creaLineaGenerica(int numero, String nome, boolean isUrbana) {
        Fermata[] fermate = new Fermata[5];
        fermate[0] = new Fermata(1, "Trento FS"); // Give dummy lines the hub crossing
        for (int i = 1; i < 5; i++) {
            fermate[i] = new Fermata(i + 1, "Fermata Generica " + (i + 1) + " (" + nome + ")");
        }
        
        if (isUrbana) {
            return new LineaUrbana(numero, nome, fermate);
        } else {
            return new LineaExtraUrbana(numero, nome, fermate);
        }
    }

    // NUOVO METODO STATEFUL: Filtra tutte le linee (Urbane/Extra/Treni) che passano fisicamente per il nome della fermata richiesta.
    public List<Linea> getLineePassanti(String nomeFermata) {
        List<Linea> passanti = new ArrayList<>();
        
        List<Linea> tutteLinee = new ArrayList<>();
        tutteLinee.addAll(lineeUrbane);
        tutteLinee.addAll(lineeExtraUrbane);
        tutteLinee.addAll(ferrovie);
        if (funiviaSardagna != null) tutteLinee.add(funiviaSardagna);
        
        for (Linea l : tutteLinee) {
            for (Fermata f : l.getFermate()) {
                if (f.getNome().equalsIgnoreCase(nomeFermata)) {
                    passanti.add(l);
                    break;
                }
            }
        }
        return passanti;
    }

    public List<Linea> getLineeUrbane() {
        return lineeUrbane;
    }

    public List<Linea> getLineeExtraUrbane() {
        return lineeExtraUrbane;
    }

    public List<LineaFerroviaria> getFerrovie() {
        return ferrovie;
    }

    public Funivia getFuniviaSardagna() {
        return funiviaSardagna;
    }
}
