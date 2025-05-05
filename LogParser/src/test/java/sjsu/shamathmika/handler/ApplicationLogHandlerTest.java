package sjsu.shamathmika.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sjsu.shamathmika.core.LogHandler;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationLogHandlerTest {
	private final ByteArrayOutputStream output = new ByteArrayOutputStream();
	
	@BeforeEach
	public void setUp () {
		System.setOut(new PrintStream(output));
	}
	
	@Test
	public void testValidApplicationLogHandled () {
		String log = "timestamp=2024-02-24T16:22:20Z level=INFO message=\"Scheduled maintenance starting\" host=webserver1";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("ApplicationLogHandler handled"));
	}
	
	@Test
	public void testInvalidApplicationLogMissingLevelHandled () {
		String log = "timestamp=2024-02-24T16:22:20Z message=\"Scheduled maintenance starting\" host=webserver1";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testValidApplicationLogOtherKeysMissingHandled () {
		String log = "level=INFO";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("ApplicationLogHandler handled"));
	}
	
	@Test
	public void testInvalidApplicationLogWithNullNextHandler () {
		String logEntry = "timestamp=2024-02-24T16:22:20Z message=\"Scheduled maintenance starting\" host=webserver1";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(null);
		
		handler.handle(logEntry);
		assertFalse(output.toString().contains("Exception"));
	}
	
	@Test
	public void testValidApplicationLogWithNullNextHandler () {
		String logEntry = "level=INFO";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(null);
		
		handler.handle(logEntry);
		assertFalse(output.toString().contains("Exception"));
		assertDoesNotThrow(handler::flush);
	}
	
	@Test
	public void testLevelIsNull () {
		String logEntry = "level=";
		LogHandler handler = new ApplicationLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(logEntry);
		assertTrue(output.toString().contains("level is null"));
	}
}
