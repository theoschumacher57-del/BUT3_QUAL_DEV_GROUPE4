package modele;

import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;

public class TestDrone {

    private static final Position3D DEPART = new Position3D(1, 2, 3);

    private Perimetre perimetre;
    private Drone drone;

    @Before
    public void setUp() {
        // Zone de 0 à 5 en X et Y, altitude de 0 (le sol) à 10.
        perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
        drone = new Drone(DEPART, NORTH, perimetre);
    }

    // ----- US4 : classe Drone et position 3D -----

    @Test
    public void testEtatInitial() {
        assertEquals(DEPART, drone.getPosition());
        assertEquals(NORTH, drone.getSens());
        assertSame(perimetre, drone.getPerimetre());
    }

    // ----- US4 : position de départ mémorisée -----

    @Test
    public void testPositionDepartEgaleALaPositionInitiale() {
        assertEquals(DEPART, drone.getPositionDepart());
    }

    @Test
    public void testPositionDepartConserveeApresPlusieursDeplacements() {
        drone.setPosition(new Position3D(4, 4, 9));
        drone.setPosition(new Position3D(0, 5, 0));
        assertEquals(new Position3D(0, 5, 0), drone.getPosition());
        assertEquals(DEPART, drone.getPositionDepart());
    }

    // ----- US4 : limites X, Y, Z respectées -----

    @Test
    public void testDeplacementSurUnBordAccepte() {
        drone.setPosition(new Position3D(5, 5, 10));
        assertEquals(new Position3D(5, 5, 10), drone.getPosition());
    }

    @Test
    public void testDeplacementHorsPerimetreRefuseEtDroneNeBougePas() {
        try {
            drone.setPosition(new Position3D(1, 2, 11));
            fail("Une position hors du périmètre aurait dû être refusée");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("hors du périmètre"));
        }
        assertEquals(DEPART, drone.getPosition());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDeplacementVersNullRefuse() {
        drone.setPosition(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationHorsPerimetreRefusee() {
        new Drone(new Position3D(6, 2, 3), NORTH, perimetre);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansPositionRefusee() {
        new Drone(null, NORTH, perimetre);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansPerimetreRefusee() {
        new Drone(DEPART, NORTH, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansOrientationRefusee() {
        new Drone(DEPART, null, perimetre);
    }

    // ----- Orientation -----

    @Test
    public void testChangerOrientation() {
        drone.setSens(EAST);
        assertEquals(EAST, drone.getSens());
    }

    @Test
    public void testOrientationNullRefuseeEtOrientationInchangee() {
        try {
            drone.setSens(null);
            fail("Une orientation nulle aurait dû être refusée");
        } catch (IllegalArgumentException e) {
            assertEquals(NORTH, drone.getSens());
        }
    }

    // ----- US5 : en vol ou au sol -----

    @Test
    public void testEnVolAuDessusDuSol() {
        assertTrue(drone.estEnVol());
    }

    @Test
    public void testPasEnVolAuSol() {
        drone.setPosition(new Position3D(1, 2, 0));
        assertFalse(drone.estEnVol());
    }

    // ----- Affichage -----

    @Test
    public void testToString() {
        assertEquals("Drone : position X = 1, Y = 2, Z = 3, orienté : NORTH", drone.toString());
    }
}