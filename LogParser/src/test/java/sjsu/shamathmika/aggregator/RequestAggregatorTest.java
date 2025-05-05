package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class RequestAggregatorTest {
	private final ObjectMapper mapper = new ObjectMapper();
	
	@Test
	void testAddAndBuildJsonWithMultipleStatusCodes () throws IOException {
		RequestAggregator aggregator = new RequestAggregator();
		aggregator.add("/api/update", 100, 100);
		aggregator.add("/api/update", 200, 200);
		aggregator.add("/api/update", 250, 250);
		aggregator.add("/api/update", 300, 300);
		aggregator.add("/api/update", 400, 400);
		aggregator.add("/api/update", 500, 500);
		aggregator.add("/api/update", 600, 600);
		
		aggregator.writeJson("test_request.json");
		
		File file = new File("output/test_request.json");
		assertTrue(file.exists());
		
		JsonNode root = mapper.readTree(file);
		JsonNode updateNode = root.get("/api/update");
		
		assertNotNull(updateNode);
		JsonNode status = updateNode.get("status_codes");
		assertEquals(2, status.get("2XX").asInt());
		assertEquals(1, status.get("4XX").asInt());
		assertEquals(1, status.get("5XX").asInt());
		
		JsonNode responseTime = updateNode.get("response_times");
		assertNotNull(responseTime);
		assertEquals(100, responseTime.get("min").asInt());
		assertEquals(300, responseTime.get("50_percentile").asInt());
		assertEquals(600, responseTime.get("max").asInt());
		
		file.delete();
	}
	
	@Test
	void testAddWithDifferentRoutes () throws IOException {
		RequestAggregator aggregator = new RequestAggregator();
		aggregator.add("/api/update", 200, 200);
		aggregator.add("/api/status", 550, 550);
		
		aggregator.writeJson("test_request.json");
		
		File file = new File("output/test_request.json");
		assertTrue(file.exists());
		
		JsonNode root = mapper.readTree(file);
		assertTrue(root.has("/api/update"));
		assertTrue(root.has("/api/status"));
		
		assertEquals(1, root.get("/api/update").get("status_codes").get("2XX").asInt());
		assertEquals(1, root.get("/api/status").get("status_codes").get("5XX").asInt());
		
		file.delete();
	}
	
	@Test
	void testAggregatorReturnsEmptyJson () throws IOException {
		RequestAggregator aggregator = new RequestAggregator();
		aggregator.writeJson("test_request.json");
		
		File file = new File("output/test_request.json");
		assertTrue(file.exists());
		
		JsonNode root = mapper.readTree(file);
		assertTrue(root.isEmpty());
		
		file.delete();
	}
}
