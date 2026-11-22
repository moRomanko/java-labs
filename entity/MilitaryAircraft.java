package entity;

import interfaces.*;

public class MilitaryAircraft extends Aircraft
        implements CombatCapable, AircraftService {

    private int missiles;

    public MilitaryAircraft(String model, int capacity, double fuelLevel, int missiles) {
        super(model, capacity, fuelLevel);
        this.missiles = missiles;
    }

    @Override
    public void inspect() {
        System.out.println(model + ": техосмотр выполнен");
    }

    @Override
    public void repair() {
        System.out.println(model + ": отремонтирован");
    }

    @Override
    public void performFlight(String destination) {
        System.out.println(model + " выполняет полет в " + destination);
    }

    @Override
    public void refuel(double liters) {
        fuelLevel += liters;
        System.out.println(model + " заправлен на " + liters + " л");
    }

    @Override
    public String getInfo() {
        return "Модель: " + model + ", топливо: " + fuelLevel + ", ракеты: " + missiles;
    }

    @Override
    public void updateInfo(String model, int capacity, double fuelLevel) {
        this.model = model;
        this.capacity = capacity;
        this.fuelLevel = fuelLevel;
    }

    public void executeCombatMission() {
        System.out.println(model + ": выполняет боевое задание");
    }
}