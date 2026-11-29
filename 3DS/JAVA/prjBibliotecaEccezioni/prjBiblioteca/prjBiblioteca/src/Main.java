public class Main {
    public static void main(String[] args) {
        String titolo1 = "1984";
        String autore1 = "George Orwell";
        String titolo2 = "Fahreneit 451";
        String autore2 = "Brad Burberry";
        String titolo3 = "Il nome della rosa";
        String autore3 = "Umberto Eco";
        String titolo4 = "La fattoria degli animali";
        String autore4 = "George Orwell";
        String titolo5 = "I promessi sposi";
        String autore5 = "Alessandro Manzoni";
        String titolo6 = "Io resto qui";
        String autore6 = "Marco Balzani";


        Biblioteca biblioteca1 = new Biblioteca();


        biblioteca1.aggiungiLibro(titolo1, autore1);
        biblioteca1.aggiungiLibro(titolo2, autore2);
        biblioteca1.aggiungiLibro(titolo3, autore3);
        biblioteca1.aggiungiLibro(titolo4, autore4);
        biblioteca1.aggiungiLibro(titolo5, autore5);
        biblioteca1.aggiungiLibro(titolo6, autore6);

        biblioteca1.prenotaLibro(autore4);

        biblioteca1.consigliaLettura();

        biblioteca1.restituisciLibro(titolo4);

        System.out.println(biblioteca1.getLibriAutore("george orwell"));

        System.out.println(biblioteca1.mostraCatalogo());

        System.out.println(biblioteca1.getnLibriDisponibili());
    }
}