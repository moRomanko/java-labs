package interfaces;

public interface AircraftService {

    void inspect();

    void repair();

    void refuel(double liters);

    void performFlight(String destination);

    String getInfo();

    void updateInfo(String model, int capacity, double fuel);
}