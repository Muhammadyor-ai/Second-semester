import java.sql.Time;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Airline airline = new Airline("Uzbek Airways", "UA");

        Address addr1 = new Address("Street1", "Tashkent", "State", "10001", "Uzbekistan");
        Address addr2 = new Address("Street2", "Samarqand", "State", "20001", "QoraQalpoq");

        Airport airport1 = new Airport("Hilton", addr1, "Hil");
        Airport airport2 = new Airport("Tashkent City", addr2, "TCY");

        Aircraft aircraft = new Aircraft("Boeing", "737-800", 2027);

        Seat seat1 = new Seat("1A", SeatType.REGULAR, SeatClass.BUSINESS);
        Seat seat2 = new Seat("12A", SeatType.REGULAR, SeatClass.ECONOMY);

        aircraft.addSeat(seat1);
        aircraft.addSeat(seat2);

        Flight flight = new Flight("UZB101", airport1, airport2, 4000);
        airline.addFlight(flight);

        WeeklySchedule ws = new WeeklySchedule(1, Time.valueOf("10:00:00"));
        flight.addFlightSchedule(ws);

        FlightInstance instance = new FlightInstance(new Time(12, 13,14), "Gate A1", FlightStatus.SCHEDULED, aircraft);
        flight.addFlightInstance(instance);

        Passenger passenger = new Passenger("Garri", "P123456", new Date());

        FlightSeat flightSeat = new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY, 350, "67");

        Map<Passenger, FlightSeat> seatMap = new HashMap<>();
        seatMap.put(passenger, flightSeat);

        FlightReservation reservation = new FlightReservation("RES001", instance, seatMap, new Date(), ReservationStatus.CONFIRMED);

        System.out.println("Reservation created for passengers:");
        for (Passenger p : reservation.getPassengers()) {
            System.out.println(p.getPassportNumber());
        }

        Payment payment = new CreditCardTransaction(1, 350, PaymentStatus.PENDING, "Garri");
        payment.makeTransaction();

        System.out.println("Payment completed.");

        Account account = new Account("user1", "password", AccountStatus.ACTIVE);
        Customer customer = new Customer("Garri", addr1, "garry@email.com", "123456", account, "1234");

        Notification notification = new EmailNotification(1, new Date(), "Your flight reservation is confirmed.", customer, "garri@email.com");

        notification.send();

        System.out.println("Notification sent.");
    }
}