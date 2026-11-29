import java.io.*;

public class Menu {
    Piatto[] piatti;
    int dL;

    public Menu(int dF) {
        piatti = new Piatto[dF];
        dL = 0;
    }

    public void aggiungi(Piatto p) {
        if (p == null) {
            throw new IllegalArgumentException();
        }
        else {
            piatti[dL++] = p;
        }
    }

    public void ordina(String nomePiatto) {
        int i = 0;
        boolean trovato = false;

        while (i < dL && !trovato) {
            if (nomePiatto.equalsIgnoreCase(piatti[i].getNome())) {
                piatti[i].ordina();
                trovato = true;
            }
            ++i;
        }

        if (!trovato) throw new IllegalArgumentException("Piatto non trovato: " + nomePiatto);
    }

    public String stampaTutti() {
        if (dL == 0) {
            return "Menu vuoto.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < dL; ++i) {
            sb.append(piatti[i].toString() + "\n");
        }

        return sb.toString();
    }

    public void salva(String nomeFile) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(nomeFile));

        for (int i = 0; i < dL; ++i) {
            writer.write(piatti[i].getNome() + ';' + piatti[i].getDisponibilita());
            writer.newLine();
        }

        writer.close();
    }

    public void carica(String nomeFile) throws IOException, RuntimeException {
        BufferedReader reader = new BufferedReader(new FileReader(nomeFile));
        String riga;

        dL = 0;

        while ((riga = reader.readLine()) != null) {
            try {
                String[] piatto = riga.split(";");
                piatti[dL++] = new Piatto(Integer.parseInt(piatto[1]), piatto[0]);
            } catch (Exception e) {
                throw new RuntimeException("Riga non valida, saltata: " + riga);
            }
        }

        reader.close();
    }
}
