package enumerations;

import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;
import static enumerations.EDirection.SOUTH;
import static enumerations.EDirection.WEST;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestEDirection {

	@Test
	public void testDroite() {
		assertEquals(EAST, NORTH.droite());
		assertEquals(SOUTH, EAST.droite());
		assertEquals(WEST, SOUTH.droite());
		assertEquals(NORTH, WEST.droite());
	}

	@Test
	public void testGauche() {
		assertEquals(WEST, NORTH.gauche());
		assertEquals(NORTH, EAST.gauche());
		assertEquals(EAST, SOUTH.gauche());
		assertEquals(SOUTH, WEST.gauche());
	}

	@Test
	public void testOppose() {
		assertEquals(SOUTH, NORTH.oppose());
		assertEquals(WEST, EAST.oppose());
		assertEquals(NORTH, SOUTH.oppose());
		assertEquals(EAST, WEST.oppose());
	}

	@Test
	public void testQuatreQuartsDeTourRamenentAuDepart() {
		for (EDirection d : EDirection.values()) {
			assertEquals(d, d.droite().droite().droite().droite());
			assertEquals(d, d.gauche().gauche().gauche().gauche());
		}
	}

	@Test
	public void testDroiteEtGaucheSontInverses() {
		for (EDirection d : EDirection.values()) {
			assertEquals(d, d.droite().gauche());
			assertEquals(d, d.gauche().droite());
		}
	}

	@Test
	public void testCodesEtVecteurs() {
		assertEquals("N", NORTH.getCode());
		assertEquals(0, NORTH.getDx());
		assertEquals(-1, NORTH.getDy());
	}
}
