package modele;

import java.util.ArrayList;
import java.util.List;

import interfaces.IGrille;

public class Grille implements IGrille {

	// Une grille contient un ensemble de cases.
	private List<Case> cases;

	private final int lignes;
	private final int colonnes;

	public Grille(int lignes, int colonnes) {
		if (lignes < 0 || colonnes < 0) {
			throw new IllegalArgumentException("Les dimensions de la grille doivent être positives ou nulles.");
		}
		this.lignes = lignes;
		this.colonnes = colonnes;
		initGrille(lignes, colonnes);
	}

	// Un tableau de 5 x 5 contient 36 éléments.
	@Override
	public int getTaille() {
		return cases.size();
	}

	/*
	 * @return : La case de coordonnées x et y.
	 */
	@Override
	public Case getCase(int x, int y) {
		if (!contient(x, y)) {
			throw new IllegalArgumentException("Coordonnées hors grille : (" + x + ", " + y + ")");
		}
		return this.cases.get((x * (colonnes + 1)) + y);
	}

	/*
	 * @return : true si la case (x, y) est bien dans la grille.
	 */
	@Override
	public boolean contient(int x, int y) {
		return x >= 0 && x <= lignes && y >= 0 && y <= colonnes;
	}

	/*
	 * Initialisation de la grille ...
	 */
	private void initGrille(int lignes, int colonnes) {
		cases = new ArrayList<>();
		for (int x = 0; x <= lignes; x++) {
			for (int y = 0; y <= colonnes; y++) {
				Case element = new Case(x, y);
				cases.add(element);
			}
		}
	}
}
