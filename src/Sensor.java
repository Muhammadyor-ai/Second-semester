public class Sensor {
    private String location;
    private double reading;
    public Sensor(String location, double reading) {
        this.location = location;
        if (reading < -50.0 || reading > 50.0) this.reading = 0.0;
        else this.reading = reading;
    }
    public void setMethod(double reading) {
        this.reading = reading;
    }
    public double getMethod() {
        return reading;
    }
    public void setLocation(String location) {
        this.location = location;
    }
}
