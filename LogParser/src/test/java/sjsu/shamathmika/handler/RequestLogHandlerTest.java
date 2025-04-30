package sjsu.shamathmika.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sjsu.shamathmika.core.LogHandler;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RequestLogHandlerTest {
	private final ByteArrayOutputStream output = new ByteArrayOutputStream();
	
	@BeforeEach
	public void setUp() {
		System.setOut(new PrintStream(output));
	}
	
	@Test
	public void testValidRequestLogHandled()
	{
		String log = "timestamp=2024-02-24T16:22:25Z request_method=POST request_url=\"/api/update\" response_status=202 response_time_ms=200 host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("RequestLogHandler handled"));
	}
	
	@Test
	public void testInvalidRequestLogMissingRequestURLHandled() {
		String log = "timestamp=2024-02-24T16:22:25Z request_method=POST response_status=202 response_time_ms=200 host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testInvalidRequestLogMissingResponseStatusHandled() {
		String log = "timestamp=2024-02-24T16:22:25Z request_method=POST request_url=\"/api/update\" response_time_ms=200 host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testInvalidRequestLogMissingResponseTimeMSHandled() {
		String log = "timestamp=2024-02-24T16:22:25Z request_method=POST request_url=\"/api/update\" response_status=202 host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testInvalidRequestLogMissingAllRequiredKeysHandled() {
		String log = "timestamp=2024-02-24T16:22:25Z request_method=POST host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testValidRequestLogOtherKeysMissingHandled() {
		String log = "request_url=\"/api/update\" response_status=202 response_time_ms=200";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("RequestLogHandler handled"));
	}
	
	@Test
	public void testInvalidRequestLogWithNullNextHandler() {
		String logEntry = "timestamp=2024-02-24T16:22:25Z request_method=POST host=webserver1";
		LogHandler handler = new RequestLogHandler();
		handler.setNext(null);
		
		handler.handle(logEntry);
		assertFalse(output.toString().contains("Exception"));
	}
}
