package sjsu.shamathmika.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LogParserUtilTest {
	
	@Test
	void testValueIsExtractedCorrectly () {
		String logEntry = "key=value";
		String value = LogParserUtil.getValueStringFromKey(logEntry, "key");
		assertEquals("value", value);
	}
	
	@Test
	void testValueIsExtractedCorrectlyWithSpaces () {
		String logEntry = "key=value with spaces";
		String value = LogParserUtil.getValueStringFromKey(logEntry, "key");
		assertEquals("value", value);
	}
	
	@Test
	void testValueIsExtractedCorrectlyWithQuotes () {
		String logEntry = "key=\"value\"";
		System.out.println(logEntry);
		String value = LogParserUtil.getValueStringFromKey(logEntry, "key");
		assertEquals("value", value);
	}
	
	@Test
	void testValueIsExtractedCorrectlyWithIncorrectQuotes () {
		String logEntry = "key=\"value";
		String value = LogParserUtil.getValueStringFromKey(logEntry, "key");
		assertEquals("\"value", value);
	}
	
	@Test
	void testMissingKeyReturnsNull () {
		String logEntry = "key=value";
		assertNull(LogParserUtil.getValueStringFromKey(logEntry, "missing_key"));
	}
	
	@Test
	void testMissingValueReturnsNull () {
		String logEntry = "key=";
		assertNull(LogParserUtil.getValueStringFromKey(logEntry, "key"));
	}
	
	@Test
	void testEmptyLogEntryReturnsNull () {
		String logEntry = "";
		assertNull(LogParserUtil.getValueStringFromKey(logEntry, ""));
	}
}
