import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Itinerary {
    private String customerId;
    private Airport startingAirport;
    private Airport finalAirport;
    private Date creationDate;
    private List<FlightReservation> reservations = new ArrayList<>();
    private Payment payment;
    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport, Date creationDate, List<FlightReservation> reservations) {
        this.customerId = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = creationDate;
        this.reservations = reservations;
    }
    public List<FlightReservation> getReservations() {
        return reservations;
    }
    public boolean makeReservation(FlightReservation reservation) {
        reservations.add(reservation);
        return true;
    }
    public boolean makePayment(int paymentId, double amount) {
        payment = new Payment(paymentId,  amount, PaymentStatus.COMPLETED);
        return true;
    }
}
