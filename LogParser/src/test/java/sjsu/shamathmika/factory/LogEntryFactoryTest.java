package sjsu.shamathmika.factory;

import org.junit.jupiter.api.Test;
import sjsu.shamathmika.core.LogHandler;

public class LogEntryFactoryTest {
	
	@Test
	public void testFactoryReturnsChain()
	{
		LogHandler handlerChain = LogEntryFactory.createHandlerChain();
		assert(handlerChain != null);
	}
}
