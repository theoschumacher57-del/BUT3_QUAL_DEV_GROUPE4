package strategy;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IRobot;

/**
 * Pattern Strategy : définit comment un robot exécute une instruction de
 * déplacement (A, G, D). Chaque type de robot a sa propre implémentation.
 */
public interface IDeplacementStrategy {

	void deplacer(IRobot robot, EDeplacement deplacement) throws DeplacementException;
}
