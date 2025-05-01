package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import sjsu.shamathmika.util.JsonUtil;
import sjsu.shamathmika.util.MathUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class APMAggregator extends BaseLogAggregator {
	private final Map<String, List<Double>> metricData = new HashMap<>();
	
	public void add (String metric, double value) {
		metricData.computeIfAbsent(metric, k -> new ArrayList<>()).add(value);
	}
	
	@Override
	protected ObjectNode buildJson () {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode rootNode = mapper.createObjectNode();
		
		for (Map.Entry<String, List<Double>> entry : metricData.entrySet()) {
			String metric = entry.getKey();
			List<Double> values = entry.getValue();
			List<Double> sortedValues = values.stream().sorted().collect(Collectors.toList());
			
			ObjectNode stats = mapper.createObjectNode();
			JsonUtil.putCleanDouble(stats, "minimum", sortedValues.get(0));
			JsonUtil.putCleanDouble(stats, "median", MathUtil.median(sortedValues));
			JsonUtil.putCleanDouble(stats, "average", MathUtil.average(values));
			JsonUtil.putCleanDouble(stats, "max", sortedValues.get(sortedValues.size() - 1));
			
			rootNode.set(metric, stats);
		}
		
		return rootNode;
	}
	
}
