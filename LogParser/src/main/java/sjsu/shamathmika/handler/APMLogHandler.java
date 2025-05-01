package sjsu.shamathmika.handler;

import sjsu.shamathmika.aggregator.APMAggregator;
import sjsu.shamathmika.core.LogHandler;

import static sjsu.shamathmika.util.LogParserUtil.getValueStringFromKey;

public class APMLogHandler implements LogHandler {
	private final APMAggregator aggregator = new APMAggregator();
	private LogHandler next;
	
	@Override
	public void setNext (LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle (String logEntry) {
		if (logEntry.contains("metric=") && logEntry.contains("value=")) {
			String metricString = getValueStringFromKey(logEntry, "metric");
			String valueString = getValueStringFromKey(logEntry, "value");
			
			if (metricString == null || valueString == null) {
				// TODO: If this is considered corrupted, just need to ignore. Else, pass it down the chain to next
				System.out.println("APMLogHandler: metric or value is null. Skipping: " + logEntry);
				return;
			}
			
			try {
				
				double value = Double.parseDouble(valueString);
				aggregator.add(metricString, value);
				System.out.println("APMLogHandler handled: " + logEntry);
				
			} catch (NumberFormatException e) {
				System.out.println("APMLogHandler: value is not a number. Skipping: " + logEntry);
			}
		} else if (next != null) {
			next.handle(logEntry);
		}
	}
	
	@Override
	public void flush () {
		aggregator.writeJson("apm.json");
		if (next != null) next.flush();
	}
	
}
