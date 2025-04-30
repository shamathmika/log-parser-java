package sjsu.shamathmika.handler;

import sjsu.shamathmika.core.LogHandler;

public class RequestLogHandler implements LogHandler {
	private LogHandler next;
	
	@Override
	public void setNext(LogHandler nextHandler) {
		this.next = nextHandler;
	}
	
	@Override
	public void handle(String logEntry) {
		if(logEntry.contains("request_url=") && logEntry.contains("response_time_ms=") && logEntry.contains("response_status="))
		{
			System.out.println("RequestLogHandler handled: " + logEntry);
			// TODO: Extract request_url, response_time_ms and response_status from logEntry and find min, 50, 90, 95,
			//  99, max from response_time and count of response_status - save in request.json.
		}
		else if (next != null) {
			next.handle(logEntry);
		}
	}
	
}
