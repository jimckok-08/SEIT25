package io.cucumber.core.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Properties;

public class FileUtils {
	private static final Properties credentialsProps = new Properties();
	private static boolean creadentialsLoaded = false;

	private static void loadCredentialsIfNeeded() {
		if (creadentialsLoaded) {
			return;
		}

		try (InputStream is = FileUtils.class.getClassLoader()
				.getResourceAsStream("io.cucumber.fileData/credentials.properties")){
			if (is == null){
				throw new RuntimeException("io/cucumber/fileData/credentials.properties not found");
			}
			credentialsProps.load(is);
		} catch (Exception e) {
			throw new RuntimeException("Failed to load credentials.properties", e);
		}
	}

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

		ReportHelper.logText("Reading the file: " + path.toAbsolutePath() + "...");

		// Loop through the list in the file and print them in the console
		for (String line : lines) {
			System.out.println("Line read from file: "+ line);
		}

		return lines;
	}

	// Helper to convert "Basic Auth" to "basicAuth" which is what is saved in my credentials.properties
	private static String toPropertyPrefix(String example){
		if (example == null || example.isBlank()){
			return "";
		}

		String[] words = example.trim().split("\\s+");
		StringBuilder sb = new StringBuilder(words[0].toLowerCase());

		for (int i = 1; i < words.length; i++) {
			sb.append(Character.toUpperCase(words[i].charAt(0))).append(words[i].substring(1).toLowerCase());
		}

		return sb.toString();
	}

	public static String getCredentialUserName(String example) {
		loadCredentialsIfNeeded();
		String key = toPropertyPrefix(example) + ".username";
		return credentialsProps.getProperty(key);
	}

	public static String getCredentialPassword(String example) {
		loadCredentialsIfNeeded();
		String key = toPropertyPrefix(example) + ".password";
		return credentialsProps.getProperty(key);
	}
}
