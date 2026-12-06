package strategy;

import static enumerations.ECommandeDrone.ATTERRIR;
import static enumerations.ECommandeDrone.DECOLLER;
import static enumerations.ECommandeDrone.STATIONNAIRE;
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

public class TestDroneVolStrategy {

    private IDroneStrategy strategy;
    private Perimetre perimetre;

    @Before
    public void setUp() {
        strategy = new DroneVolStrategy();
        perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
    }

    private Drone droneEn(int x, int y, int z) {
        return new Drone(new Position3D(x, y, z), NORTH, perimetre);
    }

    // ----- Décollage passe Z au-dessus de 0 -----

    @Test
    public void testDecollagePasseZAuDessusDeZero() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, DECOLLER);
        assertEquals(DroneVolStrategy.ALTITUDE_DECOLLAGE, drone.getPosition().getZ());
        assertTrue(drone.getPosition().getZ() > 0);
        assertTrue(drone.estEnVol());
    }

    @Test
    public void testDecollageNeChangeNiXNiYNiOrientation() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, DECOLLER);
        assertEquals(2, drone.getPosition().getX());
        assertEquals(3, drone.getPosition().getY());
        assertEquals(NORTH, drone.getSens());
    }

    // ----- Décoller en vol est refusé -----

    @Test(expected = DeplacementException.class)
    public void testDecollerEnVolEstRefuse() throws DeplacementException {
        strategy.executer(droneEn(2, 3, 5), DECOLLER);
    }

    @Test
    public void testDecollageRefuseNeModifiePasLaPosition() {
        Drone drone = droneEn(2, 3, 5);
        try {
            strategy.executer(drone, DECOLLER);
            fail("Décoller en vol aurait dû être refusé");
        } catch (DeplacementException e) {
            assertTrue(e.getMessage().contains("déjà en vol"));
        }
        assertEquals(new Position3D(2, 3, 5), drone.getPosition());
    }

    @Test
    public void testDeuxiemeDecollageRefuse() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, DECOLLER);
        try {
            strategy.executer(drone, DECOLLER);
            fail("Un second décollage aurait dû être refusé");
        } catch (DeplacementException e) {
            assertEquals(DroneVolStrategy.ALTITUDE_DECOLLAGE, drone.getPosition().getZ());
        }
    }

    @Test
    public void testDecollageRefuseSiLePerimetreEstTropBas() {
        Perimetre auRasDuSol = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 0));
        Drone drone = new Drone(new Position3D(2, 3, 0), NORTH, auRasDuSol);
        try {
            strategy.executer(drone, DECOLLER);
            fail("Décoller au-dessus du périmètre aurait dû être refusé");
        } catch (DeplacementException e) {
            assertTrue(e.getMessage().contains("hors du périmètre"));
        }
        assertEquals(new Position3D(2, 3, 0), drone.getPosition());
    }

    // ----- Atterrissage remet Z à 0 -----

    @Test
    public void testAtterrissageRemetZAZero() throws DeplacementException {
        Drone drone = droneEn(2, 3, 7);
        strategy.executer(drone, ATTERRIR);
        assertEquals(new Position3D(2, 3, DroneVolStrategy.ALTITUDE_SOL), drone.getPosition());
        assertFalse(drone.estEnVol());
    }

    @Test
    public void testAtterrirAuSolNeChangeRien() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, ATTERRIR);
        assertEquals(new Position3D(2, 3, 0), drone.getPosition());
    }

    @Test
    public void testAtterrissageRefuseSiLeSolEstHorsDuPerimetre() {
        Perimetre enAltitude = new Perimetre(new Position3D(0, 0, 2), new Position3D(5, 5, 10));
        Drone drone = new Drone(new Position3D(2, 3, 5), NORTH, enAltitude);
        try {
            strategy.executer(drone, ATTERRIR);
            fail("Atterrir hors du périmètre aurait dû être refusé");
        } catch (DeplacementException e) {
            assertTrue(e.getMessage().contains("hors du périmètre"));
        }
        assertEquals(new Position3D(2, 3, 5), drone.getPosition());
    }

    // ----- Stationnaire ne change aucune coordonnée -----

    @Test
    public void testStationnaireEnVolNeChangeRien() throws DeplacementException {
        Drone drone = droneEn(2, 3, 5);
        strategy.executer(drone, STATIONNAIRE);
        assertEquals(new Position3D(2, 3, 5), drone.getPosition());
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testStationnaireAuSolNeChangeRien() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, STATIONNAIRE);
        assertEquals(new Position3D(2, 3, 0), drone.getPosition());
    }

    // ----- Scénario complet -----

    @Test
    public void testVolCompletRevientAuPointDeDepart() throws DeplacementException {
        Drone drone = droneEn(2, 3, 0);
        strategy.executer(drone, DECOLLER);
        strategy.executer(drone, STATIONNAIRE);
        strategy.executer(drone, ATTERRIR);
        strategy.executer(drone, DECOLLER);
        strategy.executer(drone, ATTERRIR);
        assertEquals(drone.getPositionDepart(), drone.getPosition());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExecuterDroneNullRefuse() throws DeplacementException {
        strategy.executer(null, DECOLLER);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExecuterCommandeNulleRefusee() throws DeplacementException {
        strategy.executer(droneEn(2, 3, 0), null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEnregistrerActionCommandeNulleRefusee() {
        new DroneVolStrategy() {
            {
                enregistrerAction(null, drone -> {});
            }
        };
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEnregistrerActionNullRefusee() {
        new DroneVolStrategy() {
            {
                enregistrerAction(ECommandeDrone.STATIONNAIRE, null);
            }
        };
    }
}
