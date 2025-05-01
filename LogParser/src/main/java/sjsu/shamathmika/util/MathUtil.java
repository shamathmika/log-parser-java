package sjsu.shamathmika.util;

import java.text.DecimalFormat;
import java.util.List;

public class MathUtil {
	
	private static final DecimalFormat cleanDoubleFormat = new DecimalFormat("0.##");
	
	public static String formatDouble (double value) {
		return cleanDoubleFormat.format(value);
	}
	
	public static double average (List<Double> values) {
		return values.stream().mapToDouble(Double::doubleValue).average().orElse(0);
	}
	
	public static double median (List<Double> sortedValues) {
		int size = sortedValues.size();
		if (size == 0) return 0;
		
		if (size % 2 == 0) {
			return (sortedValues.get((size / 2) - 1) + sortedValues.get(size / 2)) / 2.0;
		} else {
			return sortedValues.get(size / 2);
		}
	}
	
	public static double percentile (List<Double> sortedValues, double percentile) {
		if (sortedValues.isEmpty()) return 0;
		
		double rank = percentile * sortedValues.size() / 100.0;
		int index = (int) Math.ceil(rank) - 1;
		return sortedValues.get(Math.max(0, Math.min(index, sortedValues.size() - 1)));
	}
}
