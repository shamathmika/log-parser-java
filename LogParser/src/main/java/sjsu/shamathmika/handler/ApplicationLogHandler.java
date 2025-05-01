package sjsu.shamathmika.handler;

import sjsu.shamathmika.aggregator.ApplicationAggregator;
import sjsu.shamathmika.core.LogHandler;

import static sjsu.shamathmika.util.LogParserUtil.getValueStringFromKey;

public class ApplicationLogHandler implements LogHandler {
	private final ApplicationAggregator aggregator = new ApplicationAggregator();
	private LogHandler next;
	
	@Override
	public void setNext (LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle (String logEntry) {
		if (logEntry.contains("level=")) {
			String levelString = getValueStringFromKey(logEntry, "level");
			if (levelString == null) {
				// TODO: If this is considered corrupted, just need to ignore. Else, pass it down the chain to next
				System.out.println("ApplicationLogHandler: level is null. Skipping: " + logEntry);
				return;
			}
			
			aggregator.add(levelString);
			System.out.println("ApplicationLogHandler handled: " + logEntry);
			
		} else if (next != null) {
			next.handle(logEntry);
		}
	}
	
	@Override
	public void flush () {
		aggregator.writeJson("application.json");
		if (next != null) next.flush();
	}
	
}
