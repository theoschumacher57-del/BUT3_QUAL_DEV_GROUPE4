package modele;

import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IGrille;
import org.junit.Assert;
import org.junit.Test;
import service.RobotManager;
import strategy.TondeuseDeplacementStrategy;

import static enumerations.EDeplacement.*;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class TestTondeuse {

    private RobotManager manager;

    @Test
    public void testDeplacementTondeuse() throws DeplacementException {
        Tondeuse tondeuse = new Tondeuse(5, 5, 1, 2, NORTH);
        manager = new RobotManager(tondeuse, new TondeuseDeplacementStrategy());
        manager.deplacement(G);
        manager.deplacement(A);
        manager.deplacement(G);
        manager.deplacement(A);
        manager.deplacement(G);
        manager.deplacement(A);
        manager.deplacement(G);
        manager.deplacement(A);
        manager.deplacement(A);
        assertEquals(1, tondeuse.getCaseFinale().getX());
        assertEquals(1, tondeuse.getCaseFinale().getY());
        assertEquals(NORTH, tondeuse.getSens());
    }

    @Test
    public void testUnAutreDeplacementTondeuse() throws DeplacementException {
        Tondeuse tondeuse = new Tondeuse(5, 5, 3, 3, EAST);
        manager = new RobotManager(tondeuse, new TondeuseDeplacementStrategy());
        manager.deplacement(A);
        manager.deplacement(A);
        manager.deplacement(D);
        manager.deplacement(A);
        manager.deplacement(A);
        manager.deplacement(D);
        manager.deplacement(A);
        manager.deplacement(D);
        manager.deplacement(D);
        manager.deplacement(A);
        assertEquals(5, tondeuse.getCaseFinale().getX());
        assertEquals(5, tondeuse.getCaseFinale().getY());
        assertEquals(EAST, tondeuse.getSens());
    }

    @Test
    public void testEtatInitialTondeuse() {
        Tondeuse tondeuse = new Tondeuse(5, 5, 1, 2, NORTH);
        assertEquals(1, tondeuse.getCaseFinale().getX());
        assertEquals(2, tondeuse.getCaseFinale().getY());
        assertEquals(NORTH, tondeuse.getSens());
    }

    @Test
    public void testToStringTondeuse() {
        Tondeuse tondeuse = new Tondeuse(5, 5, 1, 2, NORTH);
        String s = tondeuse.toString();
        assertTrue(s.contains("X = 1"));
        assertTrue(s.contains("Y = 2"));
        assertTrue(s.contains("NORTH"));
    }

    @Test(expected = DeplacementException.class)
    public void testTondeuseSortDeLaPelouse() throws DeplacementException {
        Tondeuse tondeuse = new Tondeuse(5, 5, 0, 0, NORTH);
        manager = new RobotManager(tondeuse, new TondeuseDeplacementStrategy());
        manager.deplacement(A);
    }

    @Test
    public void testInjectionGrillePartagee() {
        IGrille pelouse = new Grille(5, 5);
        Tondeuse tondeuse = new Tondeuse(pelouse, 2, 3, EDirection.NORTH);
        assertSame(pelouse, tondeuse.getPelouse());
        Assert.assertEquals(2, tondeuse.getCaseDepart().getX());
        Assert.assertEquals(3, tondeuse.getCaseDepart().getY());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansGrilleRefusee() {
        new Tondeuse((IGrille) null, 0, 0, NORTH);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationSansSensRefusee() {
        new Tondeuse(5, 5, 0, 0, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetSensNullRefuse() {
        new Tondeuse(5, 5, 0, 0, NORTH).setSens(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetCaseFinaleNullRefuse() {
        new Tondeuse(5, 5, 0, 0, NORTH).setCaseFinale(null);
    }

}
