package sjsu.shamathmika.handler;

import sjsu.shamathmika.core.LogHandler;

public class ApplicationLogHandler implements LogHandler {
	private LogHandler next;
	
	@Override
	public void setNext(LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle(String logEntry) {
		if(logEntry.contains("level="))
		{
			System.out.println("ApplicationLogHandler handled: " + logEntry);
			// TODO: Extract level from logEntry and find count of each level - save in application.json.
		}
		else if (next != null) {
			next.handle(logEntry);
		}
	}
	
}
