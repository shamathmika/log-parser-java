package sjsu.shamathmika.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sjsu.shamathmika.core.LogHandler;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DefaultLogHandlerTest {
	private final ByteArrayOutputStream output = new ByteArrayOutputStream();
	
	@BeforeEach
	public void setUp() {
		System.setOut(new PrintStream(output));
	}
	
	@Test
	public void testSetNext()
	{
		LogHandler handler = new DefaultLogHandler();
		handler.setNext(new DefaultLogHandler());
		
		assert (output.toString().contains("Default handler, no next handler set"));
	}
}
