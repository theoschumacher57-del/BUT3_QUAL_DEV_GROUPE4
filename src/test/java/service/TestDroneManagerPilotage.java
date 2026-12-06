package service;

import static enumerations.ECommandeDrone.ATTERRIR;
import static enumerations.ECommandeDrone.DECOLLER;
import static enumerations.ECommandeDrone.EST;
import static enumerations.ECommandeDrone.MONTER;
import static enumerations.ECommandeDrone.NORD;
import static enumerations.ECommandeDrone.PIVOTER_DROITE;
import static enumerations.ECommandeDrone.SUD_EST;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;

/**
 * US6 et US7 de bout en bout, à travers le DroneManager.
 */
public class TestDroneManagerPilotage {

    private DroneManager manager;

    @Before
    public void setUp() {
        Perimetre perimetre = new Perimetre(new Position3D(0, 0, 0), new Position3D(5, 5, 10));
        manager = new DroneManager(new Drone(new Position3D(2, 2, 0), NORTH, perimetre));
    }

    @Test
    public void testScenarioCompletDeVol() throws DeplacementException {
        manager.commande(DECOLLER);
        manager.commande(MONTER);
        manager.commande(EST);
        manager.commande(SUD_EST);
        manager.commande(PIVOTER_DROITE);
        assertEquals(new Position3D(4, 3, 2), manager.getDrone().getPosition());
        assertEquals(EAST, manager.getDrone().getSens());
        manager.commande(ATTERRIR);
        assertEquals(new Position3D(4, 3, 0), manager.getDrone().getPosition());
    }

    @Test(expected = DeplacementException.class)
    public void testDeplacementAuSolRefuseParLeManager() throws DeplacementException {
        manager.commande(NORD);
    }

    @Test(expected = DeplacementException.class)
    public void testSortieDuPerimetreRefuseeParLeManager() throws DeplacementException {
        manager.commande(DECOLLER);
        manager.commande(NORD);
        manager.commande(NORD);
        manager.commande(NORD);
    }
}
