package entity;

import interfaces.*;

public class CivilAircraft extends Aircraft
        implements PassengerService, AircraftService {

    private int passengersOnBoard;

    public CivilAircraft(String model, int capacity, double fuelLevel, int passengersOnBoard) {
        super(model, capacity, fuelLevel);
        this.passengersOnBoard = passengersOnBoard;
    }

    @Override
    public void inspect() {
        System.out.println(model + ": техосмотр пройден");
    }

    @Override
    public void repair() {
        System.out.println(model + ": ремонт выполнен");
    }

    @Override
    public void performFlight(String destination) {
        System.out.println(model + " выполняет рейс в " + destination);
    }

    @Override
    public void refuel(double liters) {
        fuelLevel += liters;
        System.out.println(model + " заправлен на " + liters + " л");
    }

    @Override
    public String getInfo() {
        return "Модель: " + model + ", вместимость: " + capacity + ", топливо: " + fuelLevel;
    }

    @Override
    public void updateInfo(String model, int capacity, double fuelLevel) {
        this.model = model;
        this.capacity = capacity;
        this.fuelLevel = fuelLevel;
    }

    public void servePassengers() {
        System.out.println(model + ": обслуживание пассажиров");
    }
}