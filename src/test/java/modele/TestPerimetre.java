package modele;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class TestPerimetre {

    private static final Position3D MIN = new Position3D(0, 0, 0);
    private static final Position3D MAX = new Position3D(5, 5, 10);

    private Perimetre perimetre;

    @Before
    public void setUp() {
        perimetre = new Perimetre(MIN, MAX);
    }

    // ----- Construction -----

    @Test
    public void testBornesMemorisees() {
        assertEquals(MIN, perimetre.getMin());
        assertEquals(MAX, perimetre.getMax());
    }

    @Test
    public void testPerimetreReduitAUnSeulPoint() {
        Position3D point = new Position3D(2, 2, 2);
        Perimetre unPoint = new Perimetre(point, point);
        assertTrue(unPoint.contient(point));
        assertFalse(unPoint.contient(new Position3D(2, 2, 3)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMinAbsentRefuse() {
        new Perimetre(null, MAX);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMaxAbsentRefuse() {
        new Perimetre(MIN, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testXInverseRefuse() {
        new Perimetre(new Position3D(6, 0, 0), MAX);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testYInverseRefuse() {
        new Perimetre(new Position3D(0, 6, 0), MAX);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZInverseRefuse() {
        new Perimetre(new Position3D(0, 0, 11), MAX);
    }

    @Test
    public void testMessageDErreurIndiqueLesCoins() {
        try {
            new Perimetre(MAX, MIN);
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains(MAX.toString()));
            assertTrue(e.getMessage().contains(MIN.toString()));
            return;
        }
        throw new AssertionError("Un périmètre inversé aurait dû être refusé");
    }

    // ----- contient -----

    @Test
    public void testContientUnePositionInterieure() {
        assertTrue(perimetre.contient(new Position3D(2, 3, 4)));
    }

    @Test
    public void testContientLesDeuxCoins() {
        assertTrue(perimetre.contient(MIN));
        assertTrue(perimetre.contient(MAX));
    }

    @Test
    public void testRefuseXTropPetitOuTropGrand() {
        assertFalse(perimetre.contient(new Position3D(-1, 2, 2)));
        assertFalse(perimetre.contient(new Position3D(6, 2, 2)));
    }

    @Test
    public void testRefuseYTropPetitOuTropGrand() {
        assertFalse(perimetre.contient(new Position3D(2, -1, 2)));
        assertFalse(perimetre.contient(new Position3D(2, 6, 2)));
    }

    @Test
    public void testRefuseZTropPetitOuTropGrand() {
        assertFalse(perimetre.contient(new Position3D(2, 2, -1)));
        assertFalse(perimetre.contient(new Position3D(2, 2, 11)));
    }

    @Test
    public void testNeContientPasNull() {
        assertFalse(perimetre.contient(null));
    }

    @Test
    public void testToString() {
        assertEquals("de (0, 0, 0) à (5, 5, 10)", perimetre.toString());
    }
}
