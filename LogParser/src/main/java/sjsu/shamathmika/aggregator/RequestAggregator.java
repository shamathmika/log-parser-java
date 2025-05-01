package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import sjsu.shamathmika.util.JsonUtil;
import sjsu.shamathmika.util.MathUtil;

import java.util.*;

public class RequestAggregator extends BaseLogAggregator {
	
	private final Map<String, RouteData> routeMap = new HashMap<>();
	
	public void add (String route, int statusCode, double responseTime) {
		RouteData routeData = routeMap.computeIfAbsent(route, k -> new RouteData());
		routeData.responseTimes.add(responseTime);
		
		String statusCategory = getStatusCategory(statusCode);
		routeData.responseStatusCodes.put(statusCategory, routeData.responseStatusCodes.getOrDefault(statusCategory, 0) + 1);
	}
	
	private String getStatusCategory (int statusCode) {
		if (statusCode >= 200 && statusCode < 300) return "2XX";
		if (statusCode >= 400 && statusCode < 500) return "4XX";
		if (statusCode >= 500 && statusCode < 600) return "5XX";
		return "other";
	}
	
	@Override
	protected ObjectNode buildJson () {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode rootNode = mapper.createObjectNode();
		
		for (Map.Entry<String, RouteData> entry : routeMap.entrySet()) {
			String route = entry.getKey();
			RouteData routeData = entry.getValue();
			
			List<Double> sortedData = new ArrayList<>(routeData.responseTimes);
			Collections.sort(sortedData);
			
			ObjectNode routeNode = mapper.createObjectNode();
			
			ObjectNode responseTimeStats = mapper.createObjectNode();
			JsonUtil.putCleanDouble(responseTimeStats, "min", sortedData.get(0));
			JsonUtil.putCleanDouble(responseTimeStats, "50_percentile", MathUtil.percentile(sortedData, 50));
			JsonUtil.putCleanDouble(responseTimeStats, "90_percentile", MathUtil.percentile(sortedData, 90));
			JsonUtil.putCleanDouble(responseTimeStats, "95_percentile", MathUtil.percentile(sortedData, 95));
			JsonUtil.putCleanDouble(responseTimeStats, "99_percentile", MathUtil.percentile(sortedData, 99));
			JsonUtil.putCleanDouble(responseTimeStats, "max", sortedData.get(sortedData.size() - 1));
			routeNode.set("response_time", responseTimeStats);
			
			ObjectNode statusCodes = mapper.createObjectNode();
			statusCodes.put("2XX", routeData.responseStatusCodes.getOrDefault("2XX", 0));
			statusCodes.put("4XX", routeData.responseStatusCodes.getOrDefault("4XX", 0));
			statusCodes.put("5XX", routeData.responseStatusCodes.getOrDefault("5XX", 0));
			routeNode.set("status_codes", statusCodes);
			
			rootNode.set(route, routeNode);
		}
		
		return rootNode;
	}
	
	private static class RouteData {
		List<Double> responseTimes = new ArrayList<>();
		Map<String, Integer> responseStatusCodes = new HashMap<>();
	}
}
