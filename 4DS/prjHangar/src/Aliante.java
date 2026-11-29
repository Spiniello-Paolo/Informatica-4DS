public class Aliante extends Aereomobile {
    private double coefficienteAereodinamico;

    public Aliante(String codice, int nPosti, double spazioPasseggeri, double coefficienteAereodinamico) {
        super(codice, nPosti, spazioPasseggeri);
        this.coefficienteAereodinamico = coefficienteAereodinamico;
    }

    public double getCoefficienteAereodinamico() {
        return coefficienteAereodinamico;
    }

    public String toString() {
        return "Aereo N°" + codice +
                "\n Numero posti: " + nPosti +
                "\n Spazio Passeggeri: " + spazioPasseggeri +
                "\n Coefficiente aereodinamico: " + coefficienteAereodinamico;
    }
}
