package strategy;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.D;
import static enumerations.EDeplacement.G;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;
import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import modele.Tondeuse;

public class TestTondeuseDeplacementStrategy {

	private IDeplacementStrategy strategy;

	@Before
	public void setUp() {
		strategy = new TondeuseDeplacementStrategy();
	}

	@Test
	public void testAvancerVersLeNord() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, NORTH);
		strategy.deplacer(t, A);
		assertEquals(2, t.getCaseFinale().getX());
		assertEquals(1, t.getCaseFinale().getY());
	}

	@Test
	public void testAvancerVersLEst() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, EAST);
		strategy.deplacer(t, A);
		assertEquals(3, t.getCaseFinale().getX());
		assertEquals(2, t.getCaseFinale().getY());
	}

	@Test
	public void testAvancerVersLOuest() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, WEST);
		strategy.deplacer(t, A);
		assertEquals(1, t.getCaseFinale().getX());
		assertEquals(2, t.getCaseFinale().getY());
	}

	@Test
	public void testAvancerVersLeSud() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, SOUTH);
		strategy.deplacer(t, A);
		assertEquals(2, t.getCaseFinale().getX());
		assertEquals(3, t.getCaseFinale().getY());
	}

	@Test
	public void testTournerADroiteNeBougePas() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, NORTH);
		strategy.deplacer(t, D);
		assertEquals(EAST, t.getSens());
		assertEquals(2, t.getCaseFinale().getX());
		assertEquals(2, t.getCaseFinale().getY());
	}

	@Test
	public void testTournerAGaucheNeBougePas() throws DeplacementException {
		Tondeuse t = new Tondeuse(5, 5, 2, 2, NORTH);
		strategy.deplacer(t, G);
		assertEquals(WEST, t.getSens());
		assertEquals(2, t.getCaseFinale().getX());
		assertEquals(2, t.getCaseFinale().getY());
	}

	@Test(expected = DeplacementException.class)
	public void testSortieParLeNord() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 0, 0, NORTH), A);
	}

	@Test(expected = DeplacementException.class)
	public void testSortieParLeNordSurColonneIntermediaire() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 1, 0, NORTH), A);
	}

	@Test(expected = DeplacementException.class)
	public void testSortieParLOuest() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 0, 0, WEST), A);
	}

	@Test(expected = DeplacementException.class)
	public void testSortieParLEst() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 5, 5, EAST), A);
	}

	@Test(expected = DeplacementException.class)
	public void testSortieParLeSud() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 5, 5, SOUTH), A);
	}

	@Test
	public void testPositionInchangeeApresSortie() {
		Tondeuse t = new Tondeuse(5, 5, 0, 0, NORTH);
		try {
			strategy.deplacer(t, A);
		} catch (DeplacementException e) {
			assertEquals("Déplacement Impossible !", e.getMessage());
		}
		assertEquals(0, t.getCaseFinale().getX());
		assertEquals(0, t.getCaseFinale().getY());
	}

	@Test(expected = IllegalArgumentException.class)
	public void testDeplacerRobotNullRefuse() throws DeplacementException {
		strategy.deplacer(null, A);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testDeplacerInstructionNulleRefusee() throws DeplacementException {
		strategy.deplacer(new Tondeuse(5, 5, 0, 0, NORTH), null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testEnregistrerActionDeplacementNullRefuse() {
		new TondeuseDeplacementStrategy() {
			{
				enregistrerAction(null, (robot, dep) -> {});
			}
		};
	}

	@Test(expected = IllegalArgumentException.class)
	public void testEnregistrerActionNullRefusee() {
		new TondeuseDeplacementStrategy() {
			{
				enregistrerAction(EDeplacement.A, null);
			}
		};
	}
}
