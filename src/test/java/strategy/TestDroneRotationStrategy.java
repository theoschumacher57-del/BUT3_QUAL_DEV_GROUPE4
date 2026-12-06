package strategy;

import static enumerations.ECommandeDrone.PIVOTER_DROITE;
import static enumerations.ECommandeDrone.PIVOTER_GAUCHE;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;
import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import enumerations.EDirection;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;

/**
 * rotation du drone sur lui-même.
 */
public class TestDroneRotationStrategy {

    private IDroneStrategy strategy;
    private Perimetre perimetre;

    @Before
    public void setUp() {
        strategy = new DroneVolStrategy();
        perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
    }

    private Drone droneOriente(EDirection sens) {
        return new Drone(new Position3D(2, 3, 4), sens, perimetre);
    }

    //Rotation de 90° à gauche et à droite

    @Test
    public void testPivoterADroiteTourneDe90Degres() throws DeplacementException {
        EDirection[][] cas = { { NORTH, EAST }, { EAST, SOUTH }, { SOUTH, WEST }, { WEST, NORTH } };
        for (EDirection[] c : cas) {
            Drone drone = droneOriente(c[0]);
            strategy.executer(drone, PIVOTER_DROITE);
            assertEquals("droite depuis " + c[0], c[1], drone.getSens());
        }
    }

    @Test
    public void testPivoterAGaucheTourneDe90Degres() throws DeplacementException {
        EDirection[][] cas = { { NORTH, WEST }, { WEST, SOUTH }, { SOUTH, EAST }, { EAST, NORTH } };
        for (EDirection[] c : cas) {
            Drone drone = droneOriente(c[0]);
            strategy.executer(drone, PIVOTER_GAUCHE);
            assertEquals("gauche depuis " + c[0], c[1], drone.getSens());
        }
    }

    @Test
    public void testQuatreQuartsDeTourRamenentALOrientationDeDepart() throws DeplacementException {
        Drone drone = droneOriente(NORTH);
        for (int i = 0; i < 4; i++) {
            strategy.executer(drone, PIVOTER_DROITE);
        }
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testGaucheAnnuleDroite() throws DeplacementException {
        Drone drone = droneOriente(EAST);
        strategy.executer(drone, PIVOTER_DROITE);
        strategy.executer(drone, PIVOTER_GAUCHE);
        assertEquals(EAST, drone.getSens());
    }

    // Position inchangée

    @Test
    public void testRotationNeChangePasLaPosition() throws DeplacementException {
        Drone drone = droneOriente(NORTH);
        strategy.executer(drone, PIVOTER_DROITE);
        assertEquals(new Position3D(2, 3, 4), drone.getPosition());
        strategy.executer(drone, PIVOTER_GAUCHE);
        assertEquals(new Position3D(2, 3, 4), drone.getPosition());
    }

    @Test
    public void testRotationPossibleAuSolSansDecoller() throws DeplacementException {
        Drone drone = new Drone(new Position3D(1, 1, 0), NORTH, perimetre);
        strategy.executer(drone, PIVOTER_GAUCHE);
        assertEquals(WEST, drone.getSens());
        assertEquals(new Position3D(1, 1, 0), drone.getPosition());
    }

    @Test
    public void testRotationPossibleAuBordDuPerimetre() throws DeplacementException {
        Drone drone = new Drone(perimetre.getMax(), NORTH, perimetre);
        strategy.executer(drone, PIVOTER_DROITE);
        assertEquals(EAST, drone.getSens());
        assertEquals(perimetre.getMax(), drone.getPosition());
    }
}
