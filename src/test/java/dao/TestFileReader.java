package dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.After;
import org.junit.Test;

import interfaces.IFileReader;

public class TestFileReader {

	private Path tempFile;

	@After
	public void nettoyer() throws Exception {
		if (tempFile != null) {
			Files.deleteIfExists(tempFile);
		}
	}

	@Test
	public void testLectureFichierParDefaut() throws FileNotFoundException {
		IFileReader reader = new FileReader();
		String contenu = reader.read();
		assertFalse(contenu.isEmpty());
	}

	@Test
	public void testLectureFichierPersonnalise() throws Exception {
		tempFile = Files.createTempFile("robot-test-", ".txt");
		try (PrintWriter out = new PrintWriter(tempFile.toFile())) {
			out.println("5 5");
			out.println("1 2 N");
		}
		IFileReader reader = new FileReader(tempFile.toString());
		assertEquals("5 51 2 N", reader.read());
	}

	@Test(expected = FileNotFoundException.class)
	public void testFichierIntrouvableLeveException() throws FileNotFoundException {
		new FileReader("chemin/inexistant.txt").read();
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCheminNullRefuse() {
		new FileReader(null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCheminVideRefuse() {
		new FileReader("   ");
	}
}
