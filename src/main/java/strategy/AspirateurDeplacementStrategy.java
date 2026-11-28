package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

/**
 * Déplacement d'un aspirateur : même rotation que la tondeuse, mais face à un
 * mur il ne lève pas d'exception : il fait demi-tour (comportement "rebond")
 * et reste sur sa case.
 */
public class AspirateurDeplacementStrategy implements IDeplacementStrategy {

	@Override
	public void deplacer(IRobot robot, EDeplacement deplacement) throws DeplacementException {
		switch (deplacement) {
		case A:
			avancer(robot);
			break;
		case D:
			robot.setSens(robot.getSens().droite());
			break;
		case G:
			robot.setSens(robot.getSens().gauche());
			break;
		default:
			break;
		}
	}

	private void avancer(IRobot robot) {
		int x = robot.getCaseFinale().getX();
		int y = robot.getCaseFinale().getY();
		switch (robot.getSens()) {
		case NORTH:
			y = y - 1;
			break;
		case EAST:
			x = x + 1;
			break;
		case WEST:
			x = x - 1;
			break;
		case SOUTH:
			y = y + 1;
			break;
		default:
			break;
		}
		if (robot.getPelouse().contient(x, y)) {
			robot.setCaseFinale(robot.getPelouse().getCase(x, y));
		} else {
			robot.setSens(robot.getSens().oppose());
		}
	}
}
