package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

/**
 * Déplacement d'une tondeuse : quart de tour à gauche/droite, avance d'une
 * case. Sortir de la pelouse est une erreur (DeplacementException).
 */
public class TondeuseDeplacementStrategy implements IDeplacementStrategy {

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

	private void avancer(IRobot robot) throws DeplacementException {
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
		try {
			robot.setCaseFinale(robot.getPelouse().getCase(x, y));
		} catch (Exception e) {
			throw new DeplacementException("Déplacement Impossible !");
		}
	}
}
