package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.HashMap;
import java.util.Map;

public class ApplicationAggregator extends BaseLogAggregator {
	
	private final Map<String, Integer> logLevelCounts = new HashMap<>();
	
	public void add(String level) {
		logLevelCounts.put(level, logLevelCounts.getOrDefault(level, 0) + 1);
	}
	
	@Override
	protected ObjectNode buildJson() {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode rootNode = mapper.createObjectNode();
		
		for(Map.Entry<String, Integer> entry: logLevelCounts.entrySet()) {
			rootNode.put(entry.getKey(), entry.getValue());
		}
		
		return rootNode;
	}
}
