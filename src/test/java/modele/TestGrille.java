package modele;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class TestGrille {

    private Grille grille;

    @Before
    public void setUp() {
        // Création d'une grille de 5 * 5 : 36 cases (de 0 à 5 dans chaque sens)
        this.grille = new Grille(5,5);
    }

    @Test
    public void testVerifierNombreCases() {
        // l'objectif est de vérifier que la grille contient bien le nombre de cases désiré.
        Assert.assertEquals(36, grille.getTaille());
    }

    @Test
    public void testGetCaseRetourneLesBonnesCoordonnees() {
        Case c = grille.getCase(3, 2);
        Assert.assertEquals(3, c.getX());
        Assert.assertEquals(2, c.getY());
    }

    @Test
    public void testGetCaseCoins() {
        Assert.assertEquals(0, grille.getCase(0, 0).getX());
        Assert.assertEquals(0, grille.getCase(0, 0).getY());
        Assert.assertEquals(5, grille.getCase(5, 5).getX());
        Assert.assertEquals(5, grille.getCase(5, 5).getY());
    }

    @Test
    public void testContientCasesValides() {
        Assert.assertTrue(grille.contient(0, 0));
        Assert.assertTrue(grille.contient(5, 5));
        Assert.assertTrue(grille.contient(0, 5));
        Assert.assertTrue(grille.contient(5, 0));
        Assert.assertTrue(grille.contient(2, 3));
    }

    @Test
    public void testContientRefuseCoordonneesNegatives() {
        Assert.assertFalse(grille.contient(-1, 0));
        Assert.assertFalse(grille.contient(0, -1));
        Assert.assertFalse(grille.contient(-1, -1));
    }

    @Test
    public void testContientRefuseCoordonneesTropGrandes() {
        Assert.assertFalse(grille.contient(6, 0));
        Assert.assertFalse(grille.contient(0, 6));
        Assert.assertFalse(grille.contient(6, 6));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetCaseHorsBornesNegativesRefuse() {
        grille.getCase(1, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetCaseHorsBornesSuperieuresRefuse() {
        grille.getCase(6, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationLignesNegativesRefusee() {
        new Grille(-1, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreationColonnesNegativesRefusee() {
        new Grille(5, -1);
    }

}
