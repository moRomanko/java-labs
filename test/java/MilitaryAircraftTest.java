import entity.MilitaryAircraft;
import interfaces.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MilitaryAircraftTest {

    private MilitaryAircraft aircraft;

    @BeforeEach
    void setUp() {
        aircraft = new MilitaryAircraft(
                        "Su-35",
                        1,
                        3000,
                        8);
    }

    @Test
    void constructorShouldInitializeFields() {
        assertEquals("Su-35", aircraft.getModel());
        assertEquals(1, aircraft.getCapacity());
        assertEquals(3000, aircraft.getFuelLevel());
    }

    @Test
    void refuelShouldIncreaseFuelLevel() {
        aircraft.refuel(500);

        assertEquals(3500, aircraft.getFuelLevel());
    }

    @Test
    void updateInfoShouldModifyAircraft() {
        aircraft.updateInfo(
                "Su-57",
                1,
                4500);

        assertEquals("Su-57", aircraft.getModel());
        assertEquals(4500, aircraft.getFuelLevel());
    }

    @Test
    void getInfoShouldContainModel() {
        String info = aircraft.getInfo();

        assertTrue(info.contains("Su-35"));
    }


    @Test
    void shouldRefuelThroughInterface() {
        AircraftService service = aircraft;

        service.refuel(500);

        assertEquals(3500, aircraft.getFuelLevel());
    }

    @Test
    void shouldUpdateInfoThroughInterface() {
        AircraftService service = aircraft;

        service.updateInfo(
                "Su-57",
                1,
                4500);

        assertEquals("Su-57", aircraft.getModel());
        assertEquals(1, aircraft.getCapacity());
        assertEquals(4500, aircraft.getFuelLevel());
    }

    @Test
    void shouldReturnInfoThroughInterface() {
        AircraftService service = aircraft;

        String info = service.getInfo();

        assertNotNull(info);
        assertTrue(info.contains("Su"));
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

        assertDoesNotThrow(() -> service.performFlight("Training zone"));
    }

    @Test
    void combatMissionShouldNotThrowException() {
        CombatCapable service = aircraft;

        assertDoesNotThrow(service::executeCombatMission);
    }
}


