import entity.CivilAircraft;
import interfaces.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CivilAircraftTest {

    private CivilAircraft aircraft;

    @BeforeEach
    void setUp() {
        aircraft = new CivilAircraft(
                        "Boeing 737",
                        180,
                        5000,
                        150);
    }

    @Test
    void constructorShouldInitializeFields() {
        assertEquals("Boeing 737", aircraft.getModel());
        assertEquals(180, aircraft.getCapacity());
        assertEquals(5000, aircraft.getFuelLevel());
    }

    @Test
    void refuelShouldIncreaseFuelLevel() {
        aircraft.refuel(1000);

        assertEquals(6000, aircraft.getFuelLevel());
    }

    @Test
    void updateInfoShouldModifyAircraft() {
        aircraft.updateInfo(
                "Airbus A320",
                200,
                7000);

        assertEquals("Airbus A320", aircraft.getModel());
        assertEquals(200, aircraft.getCapacity());
        assertEquals(7000, aircraft.getFuelLevel());
    }

    @Test
    void getInfoShouldContainModel() {
        String info = aircraft.getInfo();

        assertTrue(info.contains("Boeing 737"));
    }

    @Test
    void shouldRefuelThroughInterface() {
        AircraftService service = aircraft;

        service.refuel(1000);

        assertEquals(6000, aircraft.getFuelLevel());
    }

    @Test
    void shouldUpdateInfoThroughInterface() {
        AircraftService service = aircraft;

        service.updateInfo(
                "Airbus A320",
                200,
                7000);

        assertEquals("Airbus A320", aircraft.getModel());
        assertEquals(200, aircraft.getCapacity());
        assertEquals(7000, aircraft.getFuelLevel());
    }

    @Test
    void shouldReturnInfoThroughInterface() {
        AircraftService service = aircraft;

        String info = service.getInfo();

        assertNotNull(info);
        assertTrue(info.contains("Boeing"));
    }

    @Test
    void inspectShouldNotThrowException() {
        AircraftService service = aircraft;

        assertDoesNotThrow(service::inspect);
    }

    @Test
    void repairShouldNotThrowException() {
        AircraftService service = aircraft;

        assertDoesNotThrow(service::repair);
    }

    @Test
    void performFlightShouldNotThrowException() {
        AircraftService service = aircraft;

        assertDoesNotThrow(() -> service.performFlight("Paris"));
    }

    @Test
    void passengerServiceShouldNotThrowException() {
        assertDoesNotThrow(aircraft::servePassengers);
    }

}