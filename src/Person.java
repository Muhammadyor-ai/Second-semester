import javax.management.Notification;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Person {
    private String name;
    private Address address;
    private String email;
    private String phone;
    private Account account;
    public Person(String name, Address address, String email, String phone, Account account) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }
}
class Admin extends Person {
    private List<Aircraft> aircraftList = new ArrayList<>();
    private List<Flight> flights = new ArrayList<>();
    public Admin(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public boolean addAircraft(Aircraft aircraft) {
        aircraftList.add(aircraft);
        return true;
    }
    public boolean addFlight(Flight flight) {
        flights.add(flight);
        return true;
    }
    public boolean blockUser(Account account) {
        account.setStatus(AccountStatus.BLOCKED);
        return true;
    }
}
class Crew extends Person {
    private List<FlightInstance> flightInstances = new ArrayList<>();
    public Crew(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public List<FlightInstance> getFlights() {
        return flightInstances;
    }
}
class Pilot extends Person {
    private List<FlightInstance> flightInstances = new ArrayList<>();
    public Pilot(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public List<FlightInstance> getFlights() {
        return flightInstances;
    }
}
class FrontDeskOfficer extends Person {
    public FrontDeskOfficer(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public Itinerary createItinerary(String customerId, Airport startingAirport, Airport finalAirport, Date creationDate, List<FlightReservation> reservations) {
        return new Itinerary(customerId, startingAirport, finalAirport, creationDate, reservations);
    }
}
