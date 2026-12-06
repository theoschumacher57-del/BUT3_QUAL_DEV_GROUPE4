package strategy;

import exceptions.DeplacementException;
import interfaces.IRobot;

/**
 * Déplacement d'une tondeuse : quart de tour à gauche/droite, avance d'une
 * case. Sortir de la pelouse est une erreur (DeplacementException).
 */
public class TondeuseDeplacementStrategy extends AbstractDeplacementStrategy {

	@Override
	protected void appliquerDeplacement(IRobot robot, int x, int y) throws DeplacementException {
		if (!robot.getPelouse().contient(x, y)) {
			throw new DeplacementException("Déplacement Impossible !");
		}
		robot.setCaseFinale(robot.getPelouse().getCase(x, y));
	}
}
