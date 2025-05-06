package sjsu.shamathmika.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class JsonUtil {
	
	public static void putFormattedDouble (ObjectNode node, String key, double value) {
		if (value == Math.floor(value)) {
			node.put(key, (int) value);
		} else {
			node.put(key, value);
		}
	}
	
	public static void writeJsonToFile (ObjectNode node, String fileName) {
		ObjectMapper mapper = new ObjectMapper();
		
		File outputDir = new File("output");
		if (!outputDir.exists()) {
			boolean created = outputDir.mkdirs();
			if (!created) {
				System.out.println("Warning: Failed to create output directory.");
			}
		}
		
		File outputFile = new File(outputDir, fileName);
		
		try (FileWriter writer = new FileWriter(outputFile)) {
			mapper.writerWithDefaultPrettyPrinter().writeValue(writer, node);
		} catch (IOException e) {
			System.out.println("Error writing JSON to " + outputFile.getPath() + ": " + e.getMessage());
		}
		
	}
	
}
