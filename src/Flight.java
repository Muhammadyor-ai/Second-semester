import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Map;

public class Flight {
    private String flightNumber;
    private Airport departure;
    private Airport arrival;
    private int durationInMinutes;
    private List<WeeklySchedule> weeklySchedules = new ArrayList<>();
    private List<CustomSchedule> customSchedules = new ArrayList<>();
    private List<FlightInstance> flightInstances = new ArrayList<>();
    public Flight(String flightNumber, Airport departure, Airport arrival, int durationInMinutes) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.durationInMinutes = durationInMinutes;
    }
    public List<FlightInstance> getInstances() {
        return flightInstances;
    }
    public boolean addFlightSchedule(WeeklySchedule schedule) {
        weeklySchedules.add(schedule);
        return true;
    }
    public boolean addFlightSchedule(CustomSchedule schedule) {
        customSchedules.add(schedule);
        return true;
    }
    public boolean cancelFlight() {
        for (FlightInstance instance : flightInstances) {
            instance.updateStatus(FlightStatus.CANCELLED);
        }
        return true;
    }
    public void addFlightInstance(FlightInstance flightInstance) {
        flightInstances.add(flightInstance);
    }
}
class FlightInstance {
    private Time departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;
    public FlightInstance(Time departureTime, String gate, FlightStatus status, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.status = status;
        this.aircraft = aircraft;
    }
    public boolean cancel() {
        status = FlightStatus.CANCELLED;
        return true;
    }

    public void updateStatus(FlightStatus status) {
        this.status = status;
    }
}
class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;

    private Map<Passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;

    public FlightReservation(String reservationNumber, FlightInstance flight, Map<Passenger, FlightSeat> seatMap, Date creationDate, ReservationStatus status) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.seatMap = seatMap;
        this.creationDate = creationDate;
        this.status = status;
    }
    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }
}
class FlightSeat extends Seat {
    private double fare;
    private String reservationNumber;
    public FlightSeat(String seatNumber, SeatType type, SeatClass _class, double fare, String reservationNumber) {
        super(seatNumber, type, _class);
        this.fare = fare;
        this.reservationNumber = reservationNumber;
    }
    public double getFare() {
        return fare;
    }
}
