import java.util.function.Supplier;

public class Hub <T> {
    private T Device;
    public void storeDevice(T item) {
        this.Device = item;
    }
    public T getDevice() {
        return Device;
    }
    public String statusReport() {
        if (Device == null) return "Device is not connected";
        else return Device.toString();
    }
}
