import java.util.ArrayList;
import java.util.List;

public class Aircraft {
    private String name;
    private String model;
    private int manufacturingYear;
    private List<Seat> seats = new ArrayList<>();
    private List<Flight> flights = new ArrayList<>();
    public Aircraft(String name, String model, int manufacturingYear) {
        this.name = name;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }
    public List<Flight> getFlights() {
        return flights;
    }
    public void addSeat(Seat seat) {
        seats.add(seat);
    }
}
class Airline {
    private String name;
    private String code;

    private List<Flight> flights = new ArrayList<>();

    public Airline(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public List<Flight> getFlights() {
        return flights;
    }
    public void addFlight(Flight flight) {
        flights.add(flight);
    }
}