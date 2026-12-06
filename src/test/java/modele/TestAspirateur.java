package modele;

import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import interfaces.IGrille;

public class TestAspirateur {

	@Test
	public void testEtatInitial() {
		Aspirateur a = new Aspirateur(5, 5, 2, 3, NORTH);
		assertEquals(2, a.getCaseFinale().getX());
		assertEquals(3, a.getCaseFinale().getY());
		assertEquals(2, a.getCaseDepart().getX());
		assertEquals(3, a.getCaseDepart().getY());
		assertEquals(NORTH, a.getSens());
		assertNotNull(a.getPelouse());
	}

	@Test
	public void testSetSensEtSetCaseFinale() {
		Aspirateur a = new Aspirateur(5, 5, 0, 0, NORTH);
		a.setSens(SOUTH);
		a.setCaseFinale(a.getPelouse().getCase(4, 4));
		assertEquals(SOUTH, a.getSens());
		assertEquals(4, a.getCaseFinale().getX());
		assertEquals(4, a.getCaseFinale().getY());
		// la case de départ ne change pas
		assertEquals(0, a.getCaseDepart().getX());
	}

	@Test
	public void testToString() {
		Aspirateur a = new Aspirateur(5, 5, 1, 2, NORTH);
		String s = a.toString();
		assertTrue(s.contains("X = 1"));
		assertTrue(s.contains("Y = 2"));
		assertTrue(s.contains("NORTH"));
	}

	@Test
	public void testInjectionGrillePartagee() {
		IGrille grille = new Grille(5, 5);
		Aspirateur a = new Aspirateur(grille, 1, 3, NORTH);
		assertSame(grille, a.getPelouse());
	}
}
