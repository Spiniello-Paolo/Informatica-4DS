public class Flight {
    private String code;
    private String departure;
    private String arrival;
    private int price;
    private int seats;
    private int availableSeat;

    public Flight(String code, String departure, String arrival, int price, int seats) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Il codice volo non può essere vuoto");
        }


        if (departure == null || departure.isEmpty() || arrival == null || arrival.isEmpty()) {
            throw new IllegalArgumentException("Le città di partenza e destinazione sono obbligatorie");
        }

        if (departure.equalsIgnoreCase(arrival)) {
            throw new IllegalArgumentException("La città di partenza non può coincidere con la destinazione");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Il prezzo deve essere maggiore di zero");
        }

        if (seats <= 0) {
            throw new IllegalArgumentException("Il numero di posti totali deve essere maggiore di zero");
        }

        this.code = code;
        this.departure = departure;
        this.arrival = arrival;
        this.price = price;
        this.seats = seats;
        this.availableSeat = seats;
    }

    public String getCode() {
        return code;
    }

    public String getDeparture() {
        return departure;
    }

    public String getArrival() {
        return arrival;
    }

    public int getPrice() {
        return price;
    }

    public int getSeats() {
        return seats;
    }

    public int getAvailableSeat() {
        return availableSeat;
    }

    public void createCode() {
        code = findFirstCons(2, departure) + findFirstCons(2, arrival) + String.format("%03d", seats);
    }

    public void bookFlight(int nSeats) throws NoSeatsAvailableException {
        if (nSeats <= 0) {
            throw new IllegalArgumentException("Il numero di posti da prenotare deve essere maggiore di zero.");
        }

        if (nSeats > availableSeat) {
            throw new NoSeatsAvailableException("Non ci sono abbastanza posti.");
        }

        availableSeat -= nSeats;
    }

    public void cancelBooking(int nSeats) {
        if (nSeats <= 0) {
            throw new IllegalArgumentException("Il numero di posti da liberare deve essere maggiore di zero.");
        }

        if (nSeats > seats - availableSeat) {
            throw new IllegalArgumentException("Non puoi liberare più posti di quanti ne siano stati prenotati.");
        }

        availableSeat += nSeats;
    }

    @Override
    public String toString() {
        String price = String.format("%.2f", this.price / 100.00);

        return code + " | " +
                departure + " --> " + arrival +
                " | €" + price +
                " | Posti: " + availableSeat + '/' + seats;
    }

    private String findFirstCons(int n, String word) {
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
}
