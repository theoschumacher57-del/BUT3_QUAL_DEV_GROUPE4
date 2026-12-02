package modele;

import enumerations.EDirection;
import interfaces.IRobot;

/**
 * État commun aux robots (position, sens, grille). Le comportement de
 * déplacement n'est PAS ici : il est porté par une IDeplacementStrategy.
 */
public abstract class AbstractRobot implements IRobot {

	private Grille pelouse;
	private Case caseDepart;
	private Case caseFinale;
	private EDirection sens;

	protected AbstractRobot(int lignes, int colonnes, int posX, int posY, EDirection sens) {
		this.pelouse = new Grille(lignes, colonnes);
		this.caseDepart = pelouse.getCase(posX, posY);
		this.caseFinale = pelouse.getCase(posX, posY);
		this.sens = sens;
	}

	@Override
	public EDirection getSens() {
		return sens;
	}

	@Override
	public void setSens(EDirection sens) {
		this.sens = sens;
	}

	@Override
	public Case getCaseFinale() {
		return caseFinale;
	}

	@Override
	public void setCaseFinale(Case caseFinale) {
		this.caseFinale = caseFinale;
	}

	@Override
	public Grille getPelouse() {
		return pelouse;
	}

	public Case getCaseDepart() {
		return caseDepart;
	}
}
