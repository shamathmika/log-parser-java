package sjsu.shamathmika.handler;

import sjsu.shamathmika.core.LogHandler;

public class APMLogHandler implements LogHandler {
	private LogHandler next;
	
	@Override
	public void setNext(LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle(String logEntry) {
		if(logEntry.contains("metric=") && logEntry.contains("value="))
		{
			System.out.println("APMLogHandler handled: " + logEntry);
			// TODO: Extract metric and value from logEntry and find min, median, average, max for each metric - save in
			//  apm.json.
		}
		else if (next != null) {
			next.handle(logEntry);
		}
	}
	
}
