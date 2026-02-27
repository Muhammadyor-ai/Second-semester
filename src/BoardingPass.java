public class BoardingPass {
    private String seatNumber;
    private String gate;
    public BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate = gate;
    }
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
    public void setGate (String gate) {
        this.gate = gate;
    }
    public String getSeatNumber() {
        return seatNumber;
    }
    public String getGate() {
        return gate;
    }
    @Override
    public String toString() {
        return "Your seat number is " + seatNumber + "\n" + "Your gate: " + gate;
    }
}
