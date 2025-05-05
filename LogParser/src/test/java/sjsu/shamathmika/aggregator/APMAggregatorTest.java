package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class APMAggregatorTest {
	
	private final ObjectMapper mapper = new ObjectMapper();
	
	@Test
	void testAddAndBuildJsonStats () throws IOException {
		APMAggregator aggregator = new APMAggregator();
		aggregator.add("cpu_usage_percent", 1);
		aggregator.add("cpu_usage_percent", 2);
		aggregator.add("cpu_usage_percent", 3);
		aggregator.writeJson("test_apm.json");
		
		File file = new File("output/test_apm.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		JsonNode cpuStats = rootNode.get("cpu_usage_percent");
		assertNotNull(cpuStats);
		assertEquals(1, cpuStats.get("minimum").asInt());
		assertEquals(2, cpuStats.get("median").asInt());
		assertEquals(2, cpuStats.get("average").asInt());
		assertEquals(3, cpuStats.get("max").asInt());
		
		file.delete();
	}
	
	@Test
	void testSingleEntryStats () throws IOException {
		APMAggregator aggregator = new APMAggregator();
		aggregator.add("cpu_usage_percent", 1);
		aggregator.writeJson("test_apm.json");
		
		File file = new File("output/test_apm.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		JsonNode cpuStats = rootNode.get("cpu_usage_percent");
		assertNotNull(cpuStats);
		assertEquals(1, cpuStats.get("minimum").asInt());
		assertEquals(1, cpuStats.get("median").asInt());
		assertEquals(1, cpuStats.get("average").asInt());
		assertEquals(1, cpuStats.get("max").asInt());
		
		file.delete();
	}
	
	
	@Test
	void testAggregatorReturnsEmptyJson () throws IOException {
		APMAggregator aggregator = new APMAggregator();
		aggregator.writeJson("test_apm.json");
		
		File file = new File("output/test_apm.json");
		assertTrue(file.exists());
		
		JsonNode rootNode = mapper.readTree(file);
		assertTrue(rootNode.isEmpty());
		
		file.delete();
	}
}
