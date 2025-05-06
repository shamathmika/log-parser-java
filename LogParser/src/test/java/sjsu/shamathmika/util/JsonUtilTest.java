package sjsu.shamathmika.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance (TestInstance.Lifecycle.PER_CLASS)
public class JsonUtilTest {
	
	private static final String OUTPUT_DIR = "output";
	private static final String TEST_FILE = "test_output.json";
	private static final File FILE = new File(OUTPUT_DIR, TEST_FILE);
	
	private void deleteRecursively (File file) {
		if (file.isDirectory()) {
			File[] files = file.listFiles();
			if (files != null) {
				for (File child : files) {
					deleteRecursively(child);
				}
			}
		}
		file.delete();
	}
	
	@AfterEach
	public void cleanUp () {
		if (FILE.exists()) {
			FILE.delete();
		}
	}
	
	@Test
	void testWriteJsonToFileCreatesAndWritesFile () {
		File outputDir = new File(OUTPUT_DIR);
		
		if (outputDir.exists()) {
			deleteRecursively(outputDir);
			outputDir.delete();
		}
		
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode node = mapper.createObjectNode();
		node.put("key", "value");
		
		JsonUtil.writeJsonToFile(node, TEST_FILE);
		
		assert (FILE.exists());
		assertTrue(FILE.exists(), "Output file not created");
		
		try {
			JsonNode readBack = mapper.readTree(FILE);
			assertEquals("value", readBack.get("key").asText());
		} catch (IOException e) {
			fail("Unable to read back written file: " + e.getMessage());
		}
	}
	
	@Test
	void testWriteJsonHandlesIOException () {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode node = mapper.createObjectNode();
		node.put("key", "value");
		
		assertDoesNotThrow(() -> JsonUtil.writeJsonToFile(node, "/invalid/!@#output.json"));
	}
	
	@Test
	void testWriteJsonToFileHandlesNullNode () {
		assertDoesNotThrow(() -> JsonUtil.writeJsonToFile(null, TEST_FILE));
	}
	
	@Test
	void testPutFormattedDouble () {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode node = mapper.createObjectNode();
		
		JsonUtil.putFormattedDouble(node, "int", 0.0);
		assertEquals(0, node.get("int").asInt());
		
		JsonUtil.putFormattedDouble(node, "double", 0.1);
		assertEquals(0.1, node.get("double").asDouble());
	}
	
	
}
