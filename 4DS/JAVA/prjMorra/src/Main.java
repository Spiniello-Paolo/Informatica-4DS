public class Main {
    public static void main(String[] args) {
        Giocatore g1 = new Giocatore("Paolo");
        Giocatore g2 = new Giocatore("Matteo");

        Morra gioco = new Morra(g1, g2);

        System.out.println(gioco.simulazione(5));
        System.out.println(gioco.simulazione(2));
        System.out.println(gioco.simulazione(3));
        System.out.println(gioco.simulazione(4));
        System.out.println(gioco.simulazione(5));

        System.out.println(gioco.statisticheGiocatori());


    }
}
