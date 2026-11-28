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

import exceptions.DeplacementException;
import modele.Aspirateur;

public class TestAspirateurDeplacementStrategy {

	private IDeplacementStrategy strategy;

	@Before
	public void setUp() {
		strategy = new AspirateurDeplacementStrategy();
	}

	@Test
	public void testAvancerDansLesQuatreDirections() throws DeplacementException {
		Aspirateur n = new Aspirateur(5, 5, 2, 2, NORTH);
		strategy.deplacer(n, A);
		assertEquals(2, n.getCaseFinale().getX());
		assertEquals(1, n.getCaseFinale().getY());

		Aspirateur e = new Aspirateur(5, 5, 2, 2, EAST);
		strategy.deplacer(e, A);
		assertEquals(3, e.getCaseFinale().getX());
		assertEquals(2, e.getCaseFinale().getY());

		Aspirateur w = new Aspirateur(5, 5, 2, 2, WEST);
		strategy.deplacer(w, A);
		assertEquals(1, w.getCaseFinale().getX());
		assertEquals(2, w.getCaseFinale().getY());

		Aspirateur s = new Aspirateur(5, 5, 2, 2, SOUTH);
		strategy.deplacer(s, A);
		assertEquals(2, s.getCaseFinale().getX());
		assertEquals(3, s.getCaseFinale().getY());
	}

	@Test
	public void testTourner() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 2, 2, NORTH);
		strategy.deplacer(a, D);
		assertEquals(EAST, a.getSens());
		strategy.deplacer(a, G);
		strategy.deplacer(a, G);
		assertEquals(WEST, a.getSens());
		assertEquals(2, a.getCaseFinale().getX());
		assertEquals(2, a.getCaseFinale().getY());
	}

	@Test
	public void testRebondAuNord() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		strategy.deplacer(a, A);
		assertEquals(SOUTH, a.getSens());
		assertEquals(0, a.getCaseFinale().getX());
		assertEquals(0, a.getCaseFinale().getY());
	}

	@Test
	public void testRebondALOuest() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 0, 3, WEST);
		strategy.deplacer(a, A);
		assertEquals(EAST, a.getSens());
		assertEquals(0, a.getCaseFinale().getX());
		assertEquals(3, a.getCaseFinale().getY());
	}

	@Test
	public void testRebondALEst() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 5, 3, EAST);
		strategy.deplacer(a, A);
		assertEquals(WEST, a.getSens());
		assertEquals(5, a.getCaseFinale().getX());
		assertEquals(3, a.getCaseFinale().getY());
	}

	@Test
	public void testRebondAuSud() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 3, 5, SOUTH);
		strategy.deplacer(a, A);
		assertEquals(NORTH, a.getSens());
		assertEquals(3, a.getCaseFinale().getX());
		assertEquals(5, a.getCaseFinale().getY());
	}

	@Test
	public void testApresRebondLAspirateurRepart() throws DeplacementException {
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		strategy.deplacer(a, A); // rebond
		strategy.deplacer(a, A); // avance vers le sud
		assertEquals(0, a.getCaseFinale().getX());
		assertEquals(1, a.getCaseFinale().getY());
		assertEquals(SOUTH, a.getSens());
	}

	@Test
	public void testAspirateurNeLevePasDException() throws DeplacementException {
		// 20 avances d'affilée dans un coin : aucune exception ne doit être levée.
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		for (int i = 0; i < 20; i++) {
			strategy.deplacer(a, A);
		}
	}
}
