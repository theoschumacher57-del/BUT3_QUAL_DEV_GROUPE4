package dao;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import interfaces.IFileReader;

public class FileReader implements IFileReader {

	private static final String DEFAULT_FILE = "src/main/resources/tondeuse.txt";

	private final String filePath;

	public FileReader() {
		this(DEFAULT_FILE);
	}

	public FileReader(String filePath) {
		if (filePath == null || filePath.trim().isEmpty()) {
			throw new IllegalArgumentException("Le chemin du fichier est obligatoire.");
		}
		this.filePath = filePath;
	}

	@Override
	public String read() throws FileNotFoundException {
		File doc = new File(filePath);
		StringBuilder content = new StringBuilder();
		try (Scanner scanner = new Scanner(doc)) {
			while (scanner.hasNextLine()) {
				content.append(scanner.nextLine());
			}
		}
		return content.toString();
	}
}
