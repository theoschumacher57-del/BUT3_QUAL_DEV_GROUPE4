package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestPosition3D {

    private final Position3D reference = new Position3D(1, 2, 3);

    @Test
    public void testCoordonnees() {
        assertEquals(1, reference.getX());
        assertEquals(2, reference.getY());
        assertEquals(3, reference.getZ());
    }

    @Test
    public void testCoordonneesNegativesAcceptees() {
        Position3D position = new Position3D(-4, -5, -6);
        assertEquals(-4, position.getX());
        assertEquals(-5, position.getY());
        assertEquals(-6, position.getZ());
    }

    @Test
    public void testToString() {
        assertEquals("(1, 2, 3)", reference.toString());
    }

    // ----- equals : chaque branche -----

    @Test
    public void testEgaleAElleMeme() {
        assertTrue(reference.equals(reference));
    }

    @Test
    public void testEgaleAUnePositionDeMemesCoordonnees() {
        Position3D copie = new Position3D(1, 2, 3);
        assertTrue(reference.equals(copie));
        assertTrue("equals doit être symétrique", copie.equals(reference));
    }

    @Test
    public void testDifferenteSiXDifferent() {
        assertFalse(reference.equals(new Position3D(9, 2, 3)));
    }

    @Test
    public void testDifferenteSiYDifferent() {
        assertFalse(reference.equals(new Position3D(1, 9, 3)));
    }

    @Test
    public void testDifferenteSiZDifferent() {
        assertFalse(reference.equals(new Position3D(1, 2, 9)));
    }

    @Test
    public void testDifferenteDeNull() {
        assertFalse(reference.equals(null));
    }

    @Test
    public void testDifferenteDUnAutreType() {
        assertFalse(reference.equals("(1, 2, 3)"));
    }

    // ----- hashCode -----

    @Test
    public void testPositionsEgalesOntLeMemeHashCode() {
        assertEquals(reference.hashCode(), new Position3D(1, 2, 3).hashCode());
    }

    @Test
    public void testHashCodeTientCompteDeLOrdre() {
        assertFalse(new Position3D(1, 2, 3).hashCode() == new Position3D(3, 2, 1).hashCode());
    }
}
