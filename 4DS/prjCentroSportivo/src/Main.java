public class Main {
    public static void main(String[] args) {
        CentroSportivo cs = new CentroSportivo();

        cs.aggiungiCampo("Cemento", "coperto, bar", 9, 17);
        cs.prenotaCampo(1, 10, 11, "Paolo");
        System.out.println(cs.mostraCampi());

        cs.prenotaCampo(1, 11, 13, "Spini");
        System.out.println(cs.mostraCampi());
    }
}
