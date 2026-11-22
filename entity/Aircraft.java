package entity;

public abstract class Aircraft {

    protected String model;
    protected int capacity;
    protected double fuelLevel;

    public Aircraft(String model, int capacity, double fuelLevel) {
        this.model = model;
        this.capacity = capacity;
        this.fuelLevel = fuelLevel;
    }

    public String getModel() {
        return model;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }
}