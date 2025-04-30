package sjsu.shamathmika.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sjsu.shamathmika.core.LogHandler;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class APMLogHandlerTest {
	private final ByteArrayOutputStream output = new ByteArrayOutputStream();
	
	@BeforeEach
	public void setUp() {
		System.setOut(new PrintStream(output));
	}
	
	@Test
	public void testValidAPMLogHandled()
	{
		String log = "timestamp=2024-02-24T16:22:15Z metric=cpu_usage_percent host=webserver1 value=72";
		LogHandler handler = new APMLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("APMLogHandler handled"));
	}
	
	@Test
	public void testInvalidAPMLogMissingMetricHandled() {
		String log = "timestamp=2024-02-24T16:22:15Z host=webserver1 value=72";
		LogHandler handler = new APMLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testInvalidAPMLogMissingValueHandled() {
		String log = "timestamp=2024-02-24T16:22:15Z metric=cpu_usage_percent host=webserver1";
		LogHandler handler = new APMLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testInvalidAPMLogMissingMetricValueHandled() {
		String log = "timestamp=2024-02-24T16:22:15Z host=webserver1";
		LogHandler handler = new APMLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("DefaultLogHandler handled"));
	}
	
	@Test
	public void testValidAPMLogOtherKeysMissingHandled() {
		String log = "metric=cpu_usage_percent value=72";
		LogHandler handler = new APMLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		handler.handle(log);
		assertTrue(output.toString().contains("APMLogHandler handled"));
	}
	
	@Test
	public void testInvalidAPMLogWithNullNextHandler() {
		String logEntry = "timestamp=2024-02-24T16:22:15Z host=webserver1";
		LogHandler handler = new APMLogHandler();
		handler.setNext(null);
		
		handler.handle(logEntry);
		assertFalse(output.toString().contains("Exception"));
	}
}
