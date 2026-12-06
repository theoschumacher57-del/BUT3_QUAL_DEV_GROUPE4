package service;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.D;
import static enumerations.EDeplacement.G;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;
import modele.Aspirateur;
import modele.Tondeuse;
import strategy.AspirateurDeplacementStrategy;
import strategy.IDeplacementStrategy;
import strategy.TondeuseDeplacementStrategy;

public class TestRobotManager {

	/** Stratégie factice qui enregistre ses appels. */
	private static class StrategieEspion implements IDeplacementStrategy {
		int appels = 0;
		IRobot dernierRobot;
		EDeplacement derniereInstruction;

		@Override
		public void deplacer(IRobot robot, EDeplacement deplacement) {
			appels++;
			dernierRobot = robot;
			derniereInstruction = deplacement;
		}
	}

	@Test
	public void testLeManagerDelegueALaStrategie() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 1, 1, NORTH);
		StrategieEspion espion = new StrategieEspion();
		RobotManager manager = new RobotManager(t, espion);

		manager.deplacement(G);
		manager.deplacement(A);
		manager.deplacement(D);

		assertEquals(3, espion.appels);
		assertSame(t, espion.dernierRobot);
		assertEquals(D, espion.derniereInstruction);
		// l'espion ne bouge pas le robot : le manager n'a aucune logique propre
		assertEquals(NORTH, t.getSens());
		assertEquals(1, t.getCaseFinale().getX());
		assertEquals(1, t.getCaseFinale().getY());
	}

	@Test
	public void testSetStrategyChangeLeComportement() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		StrategieEspion espion = new StrategieEspion();
		RobotManager manager = new RobotManager(a, espion);
		manager.deplacement(A);
		assertEquals(1, espion.appels);
		assertEquals(NORTH, a.getSens());

		manager.setStrategy(new AspirateurDeplacementStrategy());
		manager.deplacement(A); // rebond
		assertEquals(1, espion.appels);
		assertEquals(SOUTH, a.getSens());
	}

	@Test
	public void testConstructeurParDefautUtiliseLaStrategieTondeuse() {
		Tondeuse t = new Tondeuse(5, 5, 0, 0, NORTH);
		RobotManager manager = new RobotManager(t);
		try {
			manager.deplacement(A);
			org.junit.Assert.fail("Une DeplacementException était attendue");
		} catch (DeplacementException e) {
			assertEquals("Déplacement Impossible !", e.getMessage());
		}
	}

	@Test
	public void testMemeInstructionDeuxComportementsDifferents() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		new RobotManager(a, new AspirateurDeplacementStrategy()).deplacement(A);
		assertEquals(SOUTH, a.getSens());

		Tondeuse t = new Tondeuse(5, 5, 0, 0, NORTH);
		try {
			new RobotManager(t, new TondeuseDeplacementStrategy()).deplacement(A);
			org.junit.Assert.fail("Une DeplacementException était attendue");
		} catch (DeplacementException e) {
			assertEquals(NORTH, t.getSens());
		}
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreationSansRobotRefusee() {
		new RobotManager(null, new TondeuseDeplacementStrategy());
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreationSansStrategieRefusee() {
		new RobotManager(new Tondeuse(5, 5, 0, 0, NORTH), null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testSetStrategyNullRefuse() {
		new RobotManager(new Tondeuse(5, 5, 0, 0, NORTH)).setStrategy(null);
	}
}
