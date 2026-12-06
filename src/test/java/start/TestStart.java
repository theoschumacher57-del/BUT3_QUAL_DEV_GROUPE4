package start;

import static enumerations.EDeplacement.A;
import static enumerations.EDirection.NORTH;

import java.io.FileNotFoundException;

import org.junit.Test;

import enumerations.EDeplacement;
import interfaces.IFileReader;
import modele.Tondeuse;

public class TestStart {

	@Test
	public void testDemarreTondeuseMain() {
		DemarreTondeuse.main(new String[0]);
	}

	@Test
	public void testDemarreTondeuseGereDeplacementException() {
		Tondeuse tondeuse = new Tondeuse(5, 5, 0, 0, NORTH);
		DemarreTondeuse.executerEtAfficher(tondeuse, new EDeplacement[] { A });
	}

	@Test
	public void testReadFileMain() {
		ReadFile.main(new String[0]);
	}

	@Test
	public void testReadFileGereFileNotFoundException() {
		IFileReader lecteurEnErreur = new IFileReader() {
			@Override
			public String read() throws FileNotFoundException {
				throw new FileNotFoundException("introuvable");
			}
		};
		ReadFile.afficherContenu(lecteurEnErreur);
	}
}
