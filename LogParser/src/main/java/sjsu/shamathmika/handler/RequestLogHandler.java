package sjsu.shamathmika.handler;

import sjsu.shamathmika.aggregator.RequestAggregator;
import sjsu.shamathmika.core.LogHandler;

import static sjsu.shamathmika.util.LogParserUtil.getValueStringFromKey;

public class RequestLogHandler implements LogHandler {
	private final RequestAggregator aggregator = new RequestAggregator();
	private LogHandler next;
	
	@Override
	public void setNext (LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle (String logEntry) {
		if (logEntry.contains("request_url=") && logEntry.contains("response_time_ms=") && logEntry.contains("response_status=")) {
			String urlString = getValueStringFromKey(logEntry, "request_url");
			String responseTimeString = getValueStringFromKey(logEntry, "response_time_ms");
			String responseStatusString = getValueStringFromKey(logEntry, "response_status");
			
			if (urlString == null || responseTimeString == null || responseStatusString == null) {
				System.out.println("RequestLogHandler: urlString or responseTimeString or responseStatusString is null. Skipping: " + logEntry);
				return;
			}
			
			try {
				
				double responseTimeDouble = Double.parseDouble(responseTimeString);
				int statusCode = Integer.parseInt(responseStatusString);
				aggregator.add(urlString, statusCode, responseTimeDouble);
				System.out.println("RequestLogHandler handled: " + logEntry);
				
			} catch (NumberFormatException e) {
				System.out.println("RequestLogHandler: response_time_ms is not a number. Skipping: " + logEntry);
			}
		} else if (next != null) {
			next.handle(logEntry);
		}
	}
	
	@Override
	public void flush () {
		aggregator.writeJson("request.json");
		if (next != null) next.flush();
	}
	
}
