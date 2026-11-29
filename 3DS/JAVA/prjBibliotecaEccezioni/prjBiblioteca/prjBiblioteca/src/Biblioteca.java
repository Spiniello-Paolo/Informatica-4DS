public class Biblioteca {
    private Libro[] libri;
    private int nLibri;

    public Biblioteca() {
        libri = new Libro[20];
        nLibri = 0;
    }

    public Libro[] getLibri() {
        return libri;
    }

    public int getnLibri() {
        return nLibri;
    }

    public String aggiungiLibro(String titolo, String autore) {
       try {
           libri[nLibri] = new Libro(titolo, autore);
           nLibri++;
       } catch (Exception e) {
           return "Impossibile aggiungere il libro causa: " + e;
       }

       return "";
    }

    public void prenotaLibro(String autore) {
        int i = 0;
        boolean trovato = false;

        while (!trovato) {
            try {
                if (libri[i].getAutore().equalsIgnoreCase(autore)) {
                    libri[i].setDisponibile(false);
                    trovato = true;
                }
            } catch (IndexOutOfBoundsException e) {
                break;
            }
            i++;
        }
    }

    public void restituisciLibro(String titolo) {
        int i = 0;
        boolean trovato = false;

        while (!trovato) {
            try {
                if (libri[i].getTitolo().equalsIgnoreCase(titolo)) {
                    libri[i].setDisponibile(true);
                    trovato = true;
                }
            } catch (IndexOutOfBoundsException e) {
                break;
            }
            i++;
        }
    }

    public String mostraCatalogo() {
        String catalogo = "";

        for (int i = 0; i < nLibri; ++i) {
            catalogo += libri[i].toString() + "\n";
        }

        return catalogo;
    }

    public int getnLibriDisponibili() {
        int nLibriDisponibili = 0;

        for (int i = 0; i < nLibri; ++i) {
            if (libri[i].getDisponibilita()) nLibriDisponibili++;
        }

        return nLibriDisponibili;
    }

    public String getLibriAutore(String autore) {
        int nLibriAutore = 0;
        String libriAutore = "";

        for (int i = 0; i < nLibri; ++i) {
            if (libri[i].getAutore().equalsIgnoreCase(autore)) {
                libriAutore += libri[i].getTitolo() + "\n";
                nLibriAutore++;
            }
        }

        return "Nella biblioteca ci sono " + nLibriAutore + " libri di " + autore + "\n" + libriAutore;
    }

    public String consigliaLettura() {
        Libro libroConsigliato = null;

        for (int i = 0; i < nLibri; ++i) {
            if (libri[i].getDisponibilita()) {
                if (libroConsigliato == null || libri[i].getTitolo().compareToIgnoreCase(libroConsigliato.getTitolo()) < 0) {
                    libroConsigliato = libri[i];
                }
            }
        }

        return libroConsigliato.getTitolo();
    }
}
