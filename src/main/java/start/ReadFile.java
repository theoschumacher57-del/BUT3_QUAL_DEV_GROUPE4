package start;

import java.io.FileNotFoundException;

import dao.FileReader;
import interfaces.IFileReader;

public class ReadFile {

	public static void main(String[] args) {
		IFileReader reader = new FileReader();
		try {
			System.out.println(reader.read());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
}
