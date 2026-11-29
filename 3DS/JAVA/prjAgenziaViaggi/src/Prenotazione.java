public class Prenotazione {
    private String code;
    private Flight flight;
    private String passengerName;
    private int bookedSeats;
    private boolean state;

    public Prenotazione(String code, Flight flight, String passengerName, int bookedSeats) throws NoSeatsAvailableException {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Il codice prenotazione non puo essere vuoto.");
        }

        if (passengerName == null || passengerName.isEmpty()) {
            throw new IllegalArgumentException("E obbligatorio inserire un intestatario.");
        }

        if (bookedSeats <= 0) {
            throw new IllegalArgumentException("Non puoi fare una prenotazione vuota.");
        }

        this.code = code;
        this.flight = flight;
        this.passengerName = passengerName;
        this.bookedSeats = bookedSeats;
        this.state = true;

        flight.bookFlight(bookedSeats);
    }

    public void cancelBooking() {
        if (!state) {
            throw new AlreadyCanceledBookingException("La prenotazione e gia stata cancellata.");
        }

        state = false;
        flight.cancelBooking(bookedSeats);
    }

    public double calculateTotalPrice() {
        return flight.getPrice() / 100.00 * bookedSeats;
    }

    @Override
    public String toString() {
        String totalPrice = String.format("%.2f", flight.getPrice() / 100.00 * bookedSeats);
        String confirmed = state ? "CONFERMATA" : "ANNULLATA";

        return '[' + code + ']' + " | " +
                passengerName + " | " +
                flight.getCode() + " " + flight.getDeparture() + " --> " + flight.getArrival() + " | " +
                bookedSeats + " posti | €" +
                totalPrice + " | " +
                confirmed;
    }
}
