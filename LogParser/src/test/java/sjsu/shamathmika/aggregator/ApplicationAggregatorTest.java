package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ApplicationAggregatorTest {
	private final ObjectMapper mapper = new ObjectMapper();
	
	@Test
	void testSingleLevelCount () throws IOException {
		ApplicationAggregator aggregator = new ApplicationAggregator();
		aggregator.add("INFO");
		aggregator.writeJson("test_app.json");
		
		File file = new File("output/test_app.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		assertEquals(1, rootNode.get("INFO").asInt());
		
		file.delete();
	}
	
	@Test
	void testMultipleLevelsCounts () throws IOException {
		ApplicationAggregator aggregator = new ApplicationAggregator();
		aggregator.add("INFO");
		aggregator.add("INFO");
		aggregator.add("INFO");
		aggregator.add("ERROR");
		aggregator.add("ERROR");
		aggregator.add("WARN");
		aggregator.writeJson("test_app.json");
		
		File file = new File("output/test_app.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		assertEquals(3, rootNode.get("INFO").asInt());
		assertEquals(2, rootNode.get("ERROR").asInt());
		assertEquals(1, rootNode.get("WARN").asInt());
		
		file.delete();
	}
	
	@Test
	void testAggregatorReturnsEmptyJson () throws IOException {
		ApplicationAggregator aggregator = new ApplicationAggregator();
		aggregator.writeJson("test_app.json");
		
		File file = new File("output/test_app.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		assertTrue(rootNode.isEmpty());
		
		file.delete();
	}
}
