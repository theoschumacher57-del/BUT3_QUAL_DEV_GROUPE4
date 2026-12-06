package interfaces;

import modele.Case;

public interface IGrille {

	int getTaille();

	Case getCase(int x, int y);

	boolean contient(int x, int y);
}
