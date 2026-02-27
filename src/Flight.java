public class Flight {
    private String flightID;
    private String destination;
    private BoardingPass object;
    public Flight(String seatNumber, String gate, String flightID, String destination) {
        this.object = new BoardingPass(seatNumber, gate);
        this.flightID = flightID;
        this.destination = destination;
    }
    public void setFlightID(String flightID) {
        this.flightID = flightID;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
    public void setObject(String seatNumber, String gate) {
        this.object.setSeatNumber(seatNumber);
        this.object.setGate(gate);
    }
    public String getFlightID() {
        return flightID;
    }
    public String getDestination() {
        return destination;
    }
    public String getObject() {
        return object.getGate() + " " + object.getSeatNumber();
    }
}
