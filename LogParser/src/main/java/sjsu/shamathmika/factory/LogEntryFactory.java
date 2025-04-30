package sjsu.shamathmika.factory;

import sjsu.shamathmika.handler.APMLogHandler;
import sjsu.shamathmika.handler.ApplicationLogHandler;
import sjsu.shamathmika.handler.DefaultLogHandler;
import sjsu.shamathmika.handler.RequestLogHandler;
import sjsu.shamathmika.core.LogHandler;

public class LogEntryFactory {
	public static LogHandler createHandlerChain() {
		LogHandler apmHandler = new APMLogHandler();
		LogHandler applicationHandler = new ApplicationLogHandler();
		LogHandler requestHandler = new RequestLogHandler();
		LogHandler defaultHandler = new DefaultLogHandler();
		
		apmHandler.setNext(applicationHandler);
		applicationHandler.setNext(requestHandler);
		requestHandler.setNext(defaultHandler);
		
		return apmHandler;
	}
}
