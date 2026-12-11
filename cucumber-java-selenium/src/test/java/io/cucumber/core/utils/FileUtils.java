package io.cucumber.core.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
	/**
	 * Reads the fileName and outputs a file
	 *
	 * @param fileName - the fileName to be read
	 * @return lines - the lines found inside the file
	 * @throws IOException
	 *
	 * @author jkok
	 * @since 12.12.2026
	 */
	public static List<String> readFile(String fileName) throws IOException {

		Path path = Paths.get(System.getProperty("user.dir"), "src/test/resources/io.cucumber.fileData/" + fileName);

		// Read all lines into a List of Strings
		List<String> lines =  Files.readAllLines(path);

		ReportHelper.logText("Reading the file: " + path.toAbsolutePath().toString() + "...");

		// Loop through the list in the file and print them in the console
		for (String line : lines) {
			System.out.println("Line read from file: "+ line);
		}

		return lines;
	}
}
