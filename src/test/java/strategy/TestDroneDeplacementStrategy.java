package strategy;

import static enumerations.ECommandeDrone.DESCENDRE;
import static enumerations.ECommandeDrone.EST;
import static enumerations.ECommandeDrone.MONTER;
import static enumerations.ECommandeDrone.NORD;
import static enumerations.ECommandeDrone.NORD_EST;
import static enumerations.ECommandeDrone.NORD_OUEST;
import static enumerations.ECommandeDrone.OUEST;
import static enumerations.ECommandeDrone.SUD;
import static enumerations.ECommandeDrone.SUD_EST;
import static enumerations.ECommandeDrone.SUD_OUEST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;

/**
 * déplacements du drone.
 */
public class TestDroneDeplacementStrategy {

    private IDroneStrategy strategy;
    private Perimetre perimetre;

    @Before
    public void setUp() {
        strategy = new DroneVolStrategy();
        // X et Y de 0 à 5, altitude de 0 (le sol) à 10.
        perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
    }

    private Drone droneEn(int x, int y, int z) {
        return new Drone(new Position3D(x, y, z), NORTH, perimetre);
    }

    private void assertDeplacement(ECommandeDrone commande, Position3D attendue) throws DeplacementException {
        Drone drone = droneEn(2, 2, 5);
        strategy.executer(drone, commande);
        assertEquals(commande.toString(), attendue, drone.getPosition());
    }

    private void assertRefuse(Drone drone, ECommandeDrone commande, String motif) {
        Position3D avant = drone.getPosition();
        try {
            strategy.executer(drone, commande);
            fail(commande + " aurait dû être refusé");
        } catch (DeplacementException e) {
            assertTrue(e.getMessage(), e.getMessage().contains(motif));
        }
        assertEquals("Un refus ne doit pas déplacer le drone", avant, drone.getPosition());
    }

    // Déplacements X et Y

    @Test
    public void testDeplacementNordDiminueY() throws DeplacementException {
        assertDeplacement(NORD, new Position3D(2, 1, 5));
    }

    @Test
    public void testDeplacementSudAugmenteY() throws DeplacementException {
        assertDeplacement(SUD, new Position3D(2, 3, 5));
    }

    @Test
    public void testDeplacementEstAugmenteX() throws DeplacementException {
        assertDeplacement(EST, new Position3D(3, 2, 5));
    }

    @Test
    public void testDeplacementOuestDiminueX() throws DeplacementException {
        assertDeplacement(OUEST, new Position3D(1, 2, 5));
    }

    // Déplacements Z

    @Test
    public void testMonterAugmenteZ() throws DeplacementException {
        assertDeplacement(MONTER, new Position3D(2, 2, 6));
    }

    @Test
    public void testDescendreDiminueZ() throws DeplacementException {
        assertDeplacement(DESCENDRE, new Position3D(2, 2, 4));
    }

    @Test
    public void testDescendreJusquAuSolPoseLeDrone() throws DeplacementException {
        Drone drone = droneEn(2, 2, 1);
        strategy.executer(drone, DESCENDRE);
        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    // Déplacements diagonaux

    @Test
    public void testDiagonaleNordEst() throws DeplacementException {
        assertDeplacement(NORD_EST, new Position3D(3, 1, 5));
    }

    @Test
    public void testDiagonaleNordOuest() throws DeplacementException {
        assertDeplacement(NORD_OUEST, new Position3D(1, 1, 5));
    }

    @Test
    public void testDiagonaleSudEst() throws DeplacementException {
        assertDeplacement(SUD_EST, new Position3D(3, 3, 5));
    }

    @Test
    public void testDiagonaleSudOuest() throws DeplacementException {
        assertDeplacement(SUD_OUEST, new Position3D(1, 3, 5));
    }

    @Test
    public void testUnDeplacementNeChangePasLOrientation() throws DeplacementException {
        Drone drone = droneEn(2, 2, 5);
        strategy.executer(drone, SUD_EST);
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testRejoindreUnPointQuelconqueDuPerimetre() throws DeplacementException {
        Drone drone = droneEn(0, 0, 1);
        for (int i = 0; i < 5; i++) {
            strategy.executer(drone, SUD_EST);
        }
        for (int i = 0; i < 9; i++) {
            strategy.executer(drone, MONTER);
        }
        assertEquals(perimetre.getMax(), drone.getPosition());
    }

    // Refusés si le drone est au sol

    @Test
    public void testTousLesDeplacementsSontRefusesAuSol() {
        for (ECommandeDrone commande : ECommandeDrone.values()) {
            if (commande.estDeplacement()) {
                assertRefuse(droneEn(2, 2, 0), commande, "au sol");
            }
        }
    }

    @Test
    public void testDeplacementAutoriseApresDecollage() throws DeplacementException {
        Drone drone = droneEn(2, 2, 0);
        strategy.executer(drone, ECommandeDrone.DECOLLER);
        strategy.executer(drone, EST);
        assertEquals(new Position3D(3, 2, DroneVolStrategy.ALTITUDE_DECOLLAGE), drone.getPosition());
    }

    @Test
    public void testDeplacementRefuseApresAtterrissage() throws DeplacementException {
        Drone drone = droneEn(2, 2, 5);
        strategy.executer(drone, ECommandeDrone.ATTERRIR);
        assertRefuse(drone, NORD, "au sol");
    }

    //Refusés hors limites

    @Test
    public void testRefuseAuBordNord() {
        assertRefuse(droneEn(2, 0, 5), NORD, "hors du périmètre");
    }

    @Test
    public void testRefuseAuBordSud() {
        assertRefuse(droneEn(2, 5, 5), SUD, "hors du périmètre");
    }

    @Test
    public void testRefuseAuBordEst() {
        assertRefuse(droneEn(5, 2, 5), EST, "hors du périmètre");
    }

    @Test
    public void testRefuseAuBordOuest() {
        assertRefuse(droneEn(0, 2, 5), OUEST, "hors du périmètre");
    }

    @Test
    public void testRefuseAuPlafond() {
        assertRefuse(droneEn(2, 2, 10), MONTER, "hors du périmètre");
    }

    @Test
    public void testDiagonaleRefuseeSiUnSeulAxeSort() {
        assertRefuse(droneEn(5, 2, 5), NORD_EST, "hors du périmètre");
        assertRefuse(droneEn(2, 0, 5), NORD_EST, "hors du périmètre");
    }

    @Test
    public void testDiagonaleRefuseeDansUnCoin() {
        assertRefuse(droneEn(0, 5, 5), SUD_OUEST, "hors du périmètre");
    }

    @Test
    public void testDescenteRefuseeSousLePlancherDuPerimetre() {
        Perimetre enAltitude = new Perimetre(new Position3D(0, 0, 2), new Position3D(5, 5, 10));
        Drone drone = new Drone(new Position3D(2, 2, 2), NORTH, enAltitude);
        assertRefuse(drone, DESCENDRE, "hors du périmètre");
    }

    @Test
    public void testLimitesIncluses() throws DeplacementException {
        Drone drone = droneEn(4, 1, 9);
        strategy.executer(drone, NORD_EST);
        strategy.executer(drone, MONTER);
        assertEquals(new Position3D(5, 0, 10), drone.getPosition());
    }
}
