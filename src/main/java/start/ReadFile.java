package start;

import java.io.FileNotFoundException;

import dao.FileReader;
import interfaces.IFileReader;

public final class ReadFile {

	private ReadFile() {
	}

	public static void main(String[] args) {
		afficherContenu(new FileReader());
	}

	static void afficherContenu(IFileReader reader) {
		try {
			System.out.println(reader.read());
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}
}
