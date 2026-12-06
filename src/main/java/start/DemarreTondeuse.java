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

public final class DemarreTondeuse {

	private DemarreTondeuse() {
	}

	public static void main(String[] args) {
		IGrille pelouse = new Grille(5, 5);
		Tondeuse tondeuse1 = new Tondeuse(pelouse, 1, 2, NORTH);
		Tondeuse tondeuse2 = new Tondeuse(pelouse, 3, 3, EAST);

		executerEtAfficher(tondeuse1, new EDeplacement[] { G, A, G, A, G, A, G, A, A });
		executerEtAfficher(tondeuse2, new EDeplacement[] { A, A, D, A, A, D, A, D, D, A });
	}

	static void executerEtAfficher(Tondeuse tondeuse, EDeplacement[] sequence) {
		RobotManager manager = new RobotManager(tondeuse, new TondeuseDeplacementStrategy());
		try {
			for (EDeplacement deplacement : sequence) {
				manager.deplacement(deplacement);
			}
			System.out.println(tondeuse);
		} catch (DeplacementException e) {
			System.out.println(e.getMessage());
		}
	}
}
