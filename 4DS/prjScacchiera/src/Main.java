public class Main {
    public static void main(String[] args) {
        Scacchiera scacchiera = new Scacchiera();

        Alfiere alfiere = new Alfiere(7, 3);
        scacchiera.aggiungiPedina(alfiere);
        System.out.println(scacchiera.toString());
        System.out.println(alfiere.toString());
        System.out.println(scacchiera.muoviPedina(7, 3, 5, 1));
        System.out.println(alfiere.toString());

        Torre torre = new Torre(1, 7);
        scacchiera.aggiungiPedina(torre);
        System.out.println(scacchiera.toString());
        System.out.println(torre.toString());
        System.out.println(scacchiera.muoviPedina(1, 7, 1, 5));
        System.out.println(torre.toString());

        Regina regina = new Regina(2, 5);
        scacchiera.aggiungiPedina(regina);
        System.out.println(scacchiera.toString());
        System.out.println(regina.toString());
        System.out.println(scacchiera.muoviPedina(2, 5, 4, 7));
        System.out.println(regina.toString());
    }
}
