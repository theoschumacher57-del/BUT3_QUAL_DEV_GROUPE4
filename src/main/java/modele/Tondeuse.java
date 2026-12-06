package modele;

import enumerations.EDirection;
import interfaces.IGrille;

public class Tondeuse extends AbstractRobot {

	public Tondeuse(IGrille pelouse, int posX, int posY, EDirection sens) {
		super(pelouse, posX, posY, sens);
	}

	public Tondeuse(int lignes, int colonnes, int posX, int posY, EDirection sens) {
		super(lignes, colonnes, posX, posY, sens);
	}

	@Override
	public String toString() {
		return "Ma position finale est X = " + this.getCaseFinale().getX() + ", Y = " + this.getCaseFinale().getY()
				+ " et je suis orientée : " + this.getSens();
	}
}
