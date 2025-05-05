package sjsu.shamathmika.handler;

import sjsu.shamathmika.core.LogHandler;

public class DefaultLogHandler implements LogHandler {
	private LogHandler next;
	
	@Override
	public void setNext (LogHandler nextHandler) {
		System.out.println("Default handler, no next handler set");
	}
	
	@Override
	public void handle (String logEntry) {
		System.out.println("\n**** DefaultLogHandler handled unknown log type: " + logEntry + " ****\n");
	}
	
	@Override
	public void flush () {
		System.out.println("DefaultLogHandler flushing - nothing to do");
	}
	
}
