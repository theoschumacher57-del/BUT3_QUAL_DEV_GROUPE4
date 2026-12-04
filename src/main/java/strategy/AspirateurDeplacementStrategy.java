package strategy;

import interfaces.IRobot;

/**
 * Déplacement d'un aspirateur : même rotation que la tondeuse, mais face à un
 * mur il ne lève pas d'exception : il fait demi-tour (comportement "rebond")
 * et reste sur sa case.
 */
public class AspirateurDeplacementStrategy extends AbstractDeplacementStrategy {

	@Override
	protected void appliquerDeplacement(IRobot robot, int x, int y) {
		if(robot.getPelouse().contient(x, y)){
			robot.setCaseFinale(robot.getPelouse().getCase(x, y));
		}else{
			robot.setSens(robot.getSens().droite().droite());
		}
	}
}
