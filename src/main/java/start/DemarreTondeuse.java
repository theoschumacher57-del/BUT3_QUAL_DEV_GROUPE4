package start;

import static enumerations.EDeplacement.A;
import static enumerations.EDeplacement.D;
import static enumerations.EDeplacement.G;
import static enumerations.EDirection.EAST;
import static enumerations.EDirection.NORTH;

import enumerations.EDeplacement;
import exceptions.DeplacementException;
import interfaces.IGrille;
import modele.Grille;
import modele.Tondeuse;
import service.RobotManager;
import strategy.TondeuseDeplacementStrategy;

public class DemarreTondeuse {

	public static void main(String[] args) {
		IGrille pelouse = new Grille(5, 5);
		Tondeuse tondeuse1 = new Tondeuse(pelouse, 1, 2, NORTH);
		Tondeuse tondeuse2 = new Tondeuse(pelouse, 3, 3, EAST);

		try {
			executerSequence(new RobotManager(tondeuse1, new TondeuseDeplacementStrategy()),
					new EDeplacement[] { G, A, G, A, G, A, G, A, A });
			System.out.println(tondeuse1);

			executerSequence(new RobotManager(tondeuse2, new TondeuseDeplacementStrategy()),
					new EDeplacement[] { A, A, D, A, A, D, A, D, D, A });
			System.out.println(tondeuse2);
		} catch (DeplacementException e) {
			System.out.println(e.getMessage());
		}
	}

	private static void executerSequence(RobotManager manager, EDeplacement[] sequence)
			throws DeplacementException {
		for (EDeplacement deplacement : sequence) {
			manager.deplacement(deplacement);
		}
	}
}
