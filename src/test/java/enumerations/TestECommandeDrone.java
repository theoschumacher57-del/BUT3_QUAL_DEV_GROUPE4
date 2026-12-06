package enumerations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TestECommandeDrone {

    private static void assertDecalage(ECommandeDrone commande, int dx, int dy, int dz) {
        assertEquals(commande + " dx", dx, commande.getDx());
        assertEquals(commande + " dy", dy, commande.getDy());
        assertEquals(commande + " dz", dz, commande.getDz());
    }


    @Test
    public void testDecalagesHorizontaux() {
        assertDecalage(ECommandeDrone.NORD, 0, -1, 0);
        assertDecalage(ECommandeDrone.SUD, 0, 1, 0);
        assertDecalage(ECommandeDrone.EST, 1, 0, 0);
        assertDecalage(ECommandeDrone.OUEST, -1, 0, 0);
    }

    @Test
    public void testDecalagesVerticaux() {
        assertDecalage(ECommandeDrone.MONTER, 0, 0, 1);
        assertDecalage(ECommandeDrone.DESCENDRE, 0, 0, -1);
    }

    @Test
    public void testDecalagesDiagonaux() {
        assertDecalage(ECommandeDrone.NORD_EST, 1, -1, 0);
        assertDecalage(ECommandeDrone.NORD_OUEST, -1, -1, 0);
        assertDecalage(ECommandeDrone.SUD_EST, 1, 1, 0);
        assertDecalage(ECommandeDrone.SUD_OUEST, -1, 1, 0);
    }

    @Test
    public void testUnDeplacementNeBougeQueDUneCaseParAxe() {
        for (ECommandeDrone commande : ECommandeDrone.values()) {
            assertTrue(Math.abs(commande.getDx()) <= 1);
            assertTrue(Math.abs(commande.getDy()) <= 1);
            assertTrue(Math.abs(commande.getDz()) <= 1);
        }
    }

    //Les commandes de vol et de rotation ne sont pas des déplacements

    @Test
    public void testCommandesQuiNeSontPasDesDeplacements() {
        ECommandeDrone[] immobiles = { ECommandeDrone.DECOLLER, ECommandeDrone.ATTERRIR,
                ECommandeDrone.STATIONNAIRE, ECommandeDrone.PIVOTER_GAUCHE, ECommandeDrone.PIVOTER_DROITE };
        for (ECommandeDrone commande : immobiles) {
            assertFalse(commande + " ne doit pas être un déplacement", commande.estDeplacement());
            assertDecalage(commande, 0, 0, 0);
        }
    }

    @Test
    public void testCommandesDeDeplacement() {
        assertTrue(ECommandeDrone.NORD.estDeplacement());
        assertTrue(ECommandeDrone.MONTER.estDeplacement());
        assertTrue(ECommandeDrone.SUD_OUEST.estDeplacement());
    }

    @Test
    public void testTrouverDeplacementParVecteur() {
        assertEquals(ECommandeDrone.NORD_EST, ECommandeDrone.trouverDeplacement(1, -1, 0));
        assertEquals(ECommandeDrone.MONTER, ECommandeDrone.trouverDeplacement(0, 0, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testTrouverDeplacementInvalideRefuse() {
        ECommandeDrone.trouverDeplacement(0, 0, 0);
    }
}
