package service;

import static enumerations.ECommandeDrone.ATTERRIR;
import static enumerations.ECommandeDrone.DECOLLER;
import static enumerations.ECommandeDrone.STATIONNAIRE;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IDrone;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;
import strategy.DroneVolStrategy;
import strategy.IDroneStrategy;

public class TestDroneManager {

    private Drone drone;

    /** Fausse stratégie qui se contente de noter les commandes reçues. */
    private static class StrategieEspionne implements IDroneStrategy {
        private final List<ECommandeDrone> commandesRecues = new ArrayList<ECommandeDrone>();
        private IDrone droneRecu;

        @Override
        public void executer(IDrone drone, ECommandeDrone commande) {
            this.droneRecu = drone;
            commandesRecues.add(commande);
        }
    }

    @Before
    public void setUp() {
        Perimetre perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
        drone = new Drone(new Position3D(2, 2, 0), NORTH, perimetre);
    }

    @Test
    public void testGetDrone() {
        assertSame(drone, new DroneManager(drone).getDrone());
    }

    @Test
    public void testStrategieParDefautFaitVraimentVoler() throws DeplacementException {
        DroneManager manager = new DroneManager(drone);
        manager.commande(DECOLLER);
        assertEquals(new Position3D(2, 2, 1), drone.getPosition());
        manager.commande(ATTERRIR);
        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
    }

    @Test
    public void testDelegueLesCommandesALaStrategie() throws DeplacementException {
        StrategieEspionne espionne = new StrategieEspionne();
        DroneManager manager = new DroneManager(drone, espionne);
        manager.commande(DECOLLER);
        manager.commande(STATIONNAIRE);
        assertSame(drone, espionne.droneRecu);
        assertEquals(2, espionne.commandesRecues.size());
        assertEquals(DECOLLER, espionne.commandesRecues.get(0));
        assertEquals(STATIONNAIRE, espionne.commandesRecues.get(1));
    }

    @Test
    public void testChangerDeStrategieEnCoursDeRoute() throws DeplacementException {
        DroneManager manager = new DroneManager(drone);
        StrategieEspionne espionne = new StrategieEspionne();
        manager.setStrategy(espionne);
        manager.commande(DECOLLER);
        assertEquals(1, espionne.commandesRecues.size());
        assertEquals("La stratégie par défaut ne doit plus être utilisée",
                new Position3D(2, 2, 0), drone.getPosition());
    }

    @Test(expected = DeplacementException.class)
    public void testLeRefusDeLaStrategieRemonteAuPilote() throws DeplacementException {
        DroneManager manager = new DroneManager(drone);
        manager.commande(DECOLLER);
        manager.commande(DECOLLER);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansDroneRefusee() {
        new DroneManager(null, new DroneVolStrategy());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansStrategieRefusee() {
        new DroneManager(drone, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetStrategyNullRefuse() {
        new DroneManager(drone).setStrategy(null);
    }
}
