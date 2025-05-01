package sjsu.shamathmika.core;

public interface LogHandler {
	
	void setNext(LogHandler nextHandler);
	void handle(String logEntry);
	void flush();

}
