package sjsu.shamathmika.util;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilTest {
	
	@Test
	void testAverageWithValues () {
		assertEquals(2.0, MathUtil.average(Arrays.asList(1.0, 2.0, 3.0)));
	}
	
	@Test
	void testAverageWithoutValues () {
		assertEquals(0.0, MathUtil.average(Collections.emptyList()));
	}
	
	@Test
	void testMedianWithOddSize () {
		assertEquals(2.0, MathUtil.median(Arrays.asList(1.0, 2.0, 3.0)));
	}
	
	@Test
	void testMedianWithEvenSize () {
		assertEquals(2.5, MathUtil.median(Arrays.asList(1.0, 2.0, 3.0, 4.0)));
	}
	
	@Test
	void testMedianWithoutValues () {
		assertEquals(0.0, MathUtil.median(Collections.emptyList()));
	}
	
	@Test
	void testPercentile50 () {
		assertEquals(3.0, MathUtil.percentile(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), 50));
	}
	
	@Test
	void testPercentileWithoutValues () {
		assertEquals(0.0, MathUtil.percentile(Collections.emptyList(), 50));
	}
	
	@Test
	void testPercentileLowerBound () {
		assertEquals(1.0, MathUtil.percentile(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), 0));
	}
	
	@Test
	void testPercentileNegative () {
		assertEquals(1.0, MathUtil.percentile(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), -1));
	}
	
	@Test
	void testPercentileUpperBound () {
		assertEquals(5.0, MathUtil.percentile(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), 100));
	}
	
	@Test
	void testPercentileMoreThan100 () {
		assertEquals(5.0, MathUtil.percentile(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0), 200));
	}
}
