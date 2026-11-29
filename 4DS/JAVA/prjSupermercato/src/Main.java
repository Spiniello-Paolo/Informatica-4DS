import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Prodotto felpa = new Abbigliamento("Felpa", 1000, "XXS", "Marrone", "Cotone");
        Prodotto maglia = new Abbigliamento("Maglia", 4000, "M", "nero", "Cotone");
        Prodotto insalata = new Alimentari("Insalata", 500, LocalDate.parse("2026-11-23"), 5);
        Prodotto patatine = new Alimentari("Patatine", 400, LocalDate.parse("2027-05-20"), 0);
        Prodotto profumo = new CuraPersona("profumo", 5000, "vaniglia", 30);
        Prodotto cremaMani = new CuraPersona("crema", 2000, "limone", 800);

        Carrello c1 = new Carrello();
        System.out.println(c1.aggiungiProdotto(profumo));
        System.out.println(c1.aggiungiProdotto(patatine));
        System.out.println(c1.aggiungiProdotto(cremaMani));
        System.out.println(c1.aggiungiProdotto(felpa));
        System.out.println(c1.aggiungiProdotto(insalata));
        System.out.println(c1.aggiungiProdotto(maglia));

        System.out.println(c1.toString());

        System.out.println(c1.salvaCSV());

        Abbigliamento a = (Abbigliamento) maglia;
        System.out.println(a.qualitaMateriale());

        Alimentari a1 = (Alimentari) insalata;
        System.out.println(a1.isSano());

        CuraPersona cp = (CuraPersona) profumo;
        if (cp.puoVolare()) {
            System.out.println("Può andare in aereo");
        }
        else {
            System.out.println("Non può andare in aereo");
        }
    }
}
