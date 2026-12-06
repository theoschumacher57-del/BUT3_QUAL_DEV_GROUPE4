package service;

import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDroneNavigator;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;
import strategy.DroneVolStrategy;

/**
 * Tests unitaires pour US8 (pilotage par coordonnées X, Y, Z) et US9 (retour au point de départ).
 */

public class TestDroneNavigation {

    private Drone drone;
    private DroneManager manager;

    @Before
    public void setUp() {
        Perimetre perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(10, 10, 10));
        drone = new Drone(new Position3D(2, 2, 0), NORTH, perimetre);
        manager = new DroneManager(drone);
    }

    @Test
    public void testAllerVersDepuisLeSolEn3D() throws DeplacementException {
        Position3D cible = new Position3D(5, 7, 4);
        manager.allerVers(cible);

        assertEquals(cible, drone.getPosition());
        assertTrue(drone.estEnVol());
    }

    @Test
    public void testAllerVersVerticalUniquementDepuisLeSol() throws DeplacementException {
        Position3D cible = new Position3D(2, 2, 4);
        manager.allerVers(cible);

        assertEquals(cible, drone.getPosition());
        assertTrue(drone.estEnVol());
    }

    @Test
    public void testAllerVersCibleAuSolAvecDeplacementHorizontal() throws DeplacementException {
        Position3D cible = new Position3D(6, 1, 0);
        manager.allerVers(cible);

        assertEquals(cible, drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test
    public void testAllerVersCibleHorizontalPurSurXEtSurY() throws DeplacementException {
        manager.allerVers(new Position3D(5, 2, 3));
        assertEquals(new Position3D(5, 2, 3), drone.getPosition());

        manager.allerVers(new Position3D(5, 6, 3));
        assertEquals(new Position3D(5, 6, 3), drone.getPosition());
    }

    @Test
    public void testAllerVersPositionActuelleNeFaitRien() throws DeplacementException {
        Position3D depart = new Position3D(2, 2, 0);
        manager.allerVers(depart);

        assertEquals(depart, drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test(expected = DeplacementException.class)
    public void testAllerVersCibleNulleLeveException() throws DeplacementException {
        manager.allerVers(null);
    }

    @Test(expected = DeplacementException.class)
    public void testAllerVersCibleHorsPerimetreLeveException() throws DeplacementException {
        manager.allerVers(new Position3D(15, 5, 3));
    }

    @Test
    public void testAllerVersHorsPerimetreConserveEtatInitial() {
        Position3D initiale = drone.getPosition();
        try {
            manager.allerVers(new Position3D(2, 2, 25));
        } catch (DeplacementException e) {
            // Exception attendue
        }
        assertEquals(initiale, drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test
    public void testRetourPointDeDepartDepuisVol() throws DeplacementException {
        manager.allerVers(new Position3D(8, 9, 5));
        assertTrue(drone.estEnVol());

        manager.retourPointDeDepart();

        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test
    public void testRetourPointDeDepartDejaAuDepartEnVolAtterrit() throws DeplacementException {
        manager.commande(ECommandeDrone.DECOLLER);
        assertTrue(drone.estEnVol());

        manager.retourPointDeDepart();

        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNavigateurSansPiloteRefuse() {
        new DroneNavigator(null);
    }

    @Test
    public void testInjectionNavigateurPersonnaliseDansManager() throws DeplacementException {
        final Position3D[] cibleCapturee = new Position3D[1];
        IDroneNavigator navigateurFactice = new IDroneNavigator() {
            @Override
            public void allerVers(Position3D cible) {
                cibleCapturee[0] = cible;
            }

            @Override
            public void retourPointDeDepart() {
                cibleCapturee[0] = drone.getPositionDepart();
            }
        };

        DroneManager managerPersonnalise = new DroneManager(drone, new DroneVolStrategy(), navigateurFactice);
        Position3D cible = new Position3D(4, 4, 2);
        managerPersonnalise.allerVers(cible);
        assertSame(cible, cibleCapturee[0]);

        managerPersonnalise.retourPointDeDepart();
        assertEquals(drone.getPositionDepart(), cibleCapturee[0]);
    }
}
