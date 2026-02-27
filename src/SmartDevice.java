public class  SmartDevice {
    private String brand;
    private boolean isPowerOn;
    public SmartDevice(String brand, String isPowerOn) {
        this.brand = brand;
        if (isPowerOn.equals("On")) this.isPowerOn = true;
        else if (isPowerOn.equals("Off")) this.isPowerOn = false;
        else System.out.print("Please insert only On or Off for the 2-nd parameter");
    }
    public void setBrand(String brand) {this.brand = brand;}
    public void setPowerOn(String isPowerOn) {
        if (isPowerOn.equals("On")) this.isPowerOn = true;
        else if (isPowerOn.equals("Off")) this.isPowerOn = false;
        else System.out.print("Please insert only On or Off for the 2-nd parameter");
    }
    public String getBrand() {return brand;}
    public String string_isPowerOn() {
        if (isPowerOn) return "On";
        else return "Off";
    }
    @Override
    public String toString() {
        return "Brand: " + brand + "\n" + "Power is: " + string_isPowerOn();
    }
}
