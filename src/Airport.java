import java.util.ArrayList;
import java.util.List;

public class Airport {
    private String name;
    private Address address;
    private String code;
    private List<Flight> flights = new ArrayList<>();
    public List<Flight> getFlights() {
        return flights;
    }
    public Airport(String name, Address address, String code) {
        this.name = name;
        this.address = address;
        this.code = code;
    }
}