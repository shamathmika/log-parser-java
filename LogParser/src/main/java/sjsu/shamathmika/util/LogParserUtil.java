package sjsu.shamathmika.util;

public class LogParserUtil {
	
	public static String getValueStringFromKey (String logEntry, String key) {
		for (String part : logEntry.split(" ")) {
			if (part.startsWith(key + "=")) {
				String value = part.substring((key + "=").length());
				
				if (value.isEmpty()) {
					return null;
				}
				
				if (value.startsWith("\"") && value.endsWith("\"")) {
					value = value.substring(1, value.length() - 1);
				}
				return value;
			}
		}
		return null;
	}
	
}
