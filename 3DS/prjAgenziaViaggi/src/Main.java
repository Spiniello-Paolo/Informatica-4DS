import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static String createCode(String departure, String arrival, int seats) {
        return findFirstCons(2, departure) + findFirstCons(2, arrival) + String.format("%03d", seats);
    }

    public static String findFirstCons(int n, String word) {
        String cons = "";
        int cCons = 0;
        int i = 0;

        while (cCons < n && i < word.length()) {
            char c = word.toUpperCase().charAt(i);

            if (Character.isLetter(c) && c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {
                cons += c;
                ++cCons;
            }

            ++i;
        }

        return cons;
    }

    public static Flight[] setupFlight(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        int nRow = 0;

        try (Scanner countScanner = new Scanner(file)) {
            while (countScanner.hasNextLine()) {
                countScanner.nextLine();
                nRow++;
            }
        }

        Flight[] flights = new Flight[nRow];
        int nFlights = 0;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String row = reader.nextLine();
                try {
                    String[] campi = row.split("\\|");

                    if (campi.length != 4) {
                        System.out.println("Il formato della riga e errato e verra saltato: " + row);
                        continue;
                    }

                    String departure = campi[0].trim();
                    String arrival = campi[1].trim();
                    int price = Integer.parseInt(campi[2].trim());
                    int seats = Integer.parseInt(campi[3].trim());

                    String code = createCode(departure, arrival, seats);

                    flights[nFlights] = new Flight(code, departure, arrival, price, seats);
                    nFlights++;

                } catch (NumberFormatException e) {
                    System.out.println("Errore numeri nella riga: " + row);
                } catch (IllegalArgumentException e) {
                    System.out.println("Errore dati del volo: " + e.getMessage());
                }
            }
        }

        return flights;
    }

    public int searchFlight(Flight[] flights, String code) throws FlightNotFoundException {
        for (int i = 0; i < flights.length; ++i) {
            if (flights[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }

        throw new FlightNotFoundException("Volo non trovato.");
    }

    public void main(String[] args) {
        /*
        Flight[] flights = new Flight[8];

        flights[0] = new Flight("VRNP002", "Verona", "Napoli", 100000, 2);
        flights[1] = new Flight("VNMS003", "Venezia", "Amsterdam", 250000, 3);
        flights[2] = new Flight("VLZR010", "Valencia", "Zurigo", 400000, 10);
        flights[3] = new Flight("FRRM009", "Francoforte", "Roma", 230000, 9);
        flights[4] = new Flight("NPVR002", "Napoli", "Verona", 100000, 2);
        flights[5] = new Flight("LNML030", "Londra", "Milano", 120000, 30);
        flights[6] = new Flight("LSPL005", "Lisbona", "Palermo", 900000, 5);
        flights[7] = new Flight("DBRM050", "Dubai", "Roma", 999999, 50);
        */

        Flight[] flights = new Flight[0];

        try {
            flights = setupFlight("voli.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File non trovato: " + e.getMessage());
        }


        try {
            Flight f1 = new Flight("VRVR001", "Verona", "Verona", 000001, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Flight f2 = new Flight("VRZR001", "Verona", "Zurigo", 000000, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        for (int i = 0; i < flights.length; ++i) {
            System.out.println(flights[i].toString());
        }

        Prenotazione p1 = null;
        try {
            p1 = new Prenotazione("VRNP002", flights[0], "Paolo", 1);
            Prenotazione p2 = new Prenotazione("VNMS003", flights[1], "Mario", 4);
        } catch (NoSeatsAvailableException e) {
            System.out.println(e.getMessage());
        }

        p1.cancelBooking();
        System.out.println(p1.toString());

        try {
            p1.cancelBooking();
        } catch (AlreadyCanceledBookingException e) {
            System.out.println(e.getMessage());
        }

        try {
            searchFlight(flights, "VRVR001");
        } catch (FlightNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
