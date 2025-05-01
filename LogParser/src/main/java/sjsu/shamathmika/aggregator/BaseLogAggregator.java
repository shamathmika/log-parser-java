package sjsu.shamathmika.aggregator;

import com.fasterxml.jackson.databind.node.ObjectNode;
import sjsu.shamathmika.util.JsonUtil;

public abstract class BaseLogAggregator {
	
	public void writeJson (String fileName) {
		ObjectNode rootNode = buildJson();
		JsonUtil.writeJsonToFile(rootNode, fileName);
	}
	
	protected abstract ObjectNode buildJson ();
}
