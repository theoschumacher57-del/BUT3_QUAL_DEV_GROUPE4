package modele;

import enumerations.EDirection;
import interfaces.IGrille;

public class Aspirateur extends AbstractRobot {

	public Aspirateur(IGrille pelouse, int posX, int posY, EDirection sens) {
		super(pelouse, posX, posY, sens);
	}

	public Aspirateur(int lignes, int colonnes, int posX, int posY, EDirection sens) {
		super(lignes, colonnes, posX, posY, sens);
	}

	@Override
	public String toString() {
		return "Aspirateur : position finale X = " + getCaseFinale().getX() + ", Y = " + getCaseFinale().getY()
				+ ", orienté : " + getSens();
	}
}
