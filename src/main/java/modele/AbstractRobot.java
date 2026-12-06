package modele;

import enumerations.EDirection;
import interfaces.IGrille;
import interfaces.IRobot;

/**
 * État commun aux robots (position, sens, grille). Le comportement de
 * déplacement n'est PAS ici : il est porté par une IDeplacementStrategy.
 */
public abstract class AbstractRobot implements IRobot {

	private final IGrille pelouse;
	private final Case caseDepart;
	private Case caseFinale;
	private EDirection sens;

	protected AbstractRobot(IGrille pelouse, int posX, int posY, EDirection sens) {
		if (pelouse == null) {
			throw new IllegalArgumentException("La grille est obligatoire.");
		}
		if (sens == null) {
			throw new IllegalArgumentException("L'orientation est obligatoire.");
		}
		this.pelouse = pelouse;
		this.caseDepart = pelouse.getCase(posX, posY);
		this.caseFinale = this.caseDepart;
		this.sens = sens;
	}

	protected AbstractRobot(int lignes, int colonnes, int posX, int posY, EDirection sens) {
		this(new Grille(lignes, colonnes), posX, posY, sens);
	}

	@Override
	public EDirection getSens() {
		return sens;
	}

	@Override
	public void setSens(EDirection sens) {
		if (sens == null) {
			throw new IllegalArgumentException("L'orientation est obligatoire.");
		}
		this.sens = sens;
	}

	@Override
	public Case getCaseFinale() {
		return caseFinale;
	}

	@Override
	public void setCaseFinale(Case caseFinale) {
		if (caseFinale == null) {
			throw new IllegalArgumentException("La case finale est obligatoire.");
		}
		this.caseFinale = caseFinale;
	}

	@Override
	public IGrille getPelouse() {
		return pelouse;
	}

	public Case getCaseDepart() {
		return caseDepart;
	}
}
