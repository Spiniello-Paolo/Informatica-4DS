public class PMin {

    private int[][] matriceDistanze;
    private int numeroCitta;

    public PMin(int[][] distanze) {
        this.numeroCitta = distanze.length;
        this.matriceDistanze = new int[numeroCitta][numeroCitta];

        for (int i = 0; i < numeroCitta; i++) {
            for (int j = 0; j < numeroCitta; j++) {
                this.matriceDistanze[i][j] = distanze[i][j];
            }
        }
    }

    public int[] trovaPercorsoGreedy(int partenza, int arrivo) {
        boolean[] visitate = new boolean[numeroCitta];
        int[] percorsoTemp = new int[numeroCitta];

        int contatorePassi = 0;
        int attuale = partenza;

        percorsoTemp[contatorePassi] = attuale;
        contatorePassi++;
        visitate[attuale] = true;

        while (attuale != arrivo) {
            int cittaProssima = -1;
            int distanzaMinima = Integer.MAX_VALUE;

            for (int i = 0; i < numeroCitta; i++) {
                if (!visitate[i] && matriceDistanze[attuale][i] < distanzaMinima) {
                    distanzaMinima = matriceDistanze[attuale][i];
                    cittaProssima = i;
                }
            }

            attuale = cittaProssima;
            percorsoTemp[contatorePassi] = attuale;
            contatorePassi++;
            visitate[attuale] = true;
        }

        int[] percorsoFinale = new int[contatorePassi];

        for (int i = 0; i < contatorePassi; i++) {
            percorsoFinale[i] = percorsoTemp[i];
        }

        return percorsoFinale;
    }

    public int calcolaCostoPercorso(int[] percorso) {
        int costoTotale = 0;

        for (int i = 0; i < percorso.length - 1; i++) {
            costoTotale += matriceDistanze[percorso[i]][percorso[i + 1]];
        }

        return costoTotale;
    }
}
