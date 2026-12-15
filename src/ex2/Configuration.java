package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	// Rewritten all the exception messages
	public void load(Properties props) throws ConfigurationException {
		// Long Method - extracted the process of reading the values of parameters to a method
		HashMap<String, Integer> propertiesValues = loadProperties(props, new String[]{"interval", "duration", "departure"});

		// Extracted the checking if the values are all positive to a method
		positiveValuesCheck(propertiesValues);

		if (!isDivisibleBy(propertiesValues.get("duration"), propertiesValues.get("interval"))) throw new ConfigurationException("Duration must be divisible by the interval");
		if (!isDivisibleBy(propertiesValues.get("departure"), propertiesValues.get("interval"))) throw new ConfigurationException("Departure must be divisible by the interval");

		// Moved the field assignment to the very end, after all the checks
		interval = propertiesValues.get("interval");
		duration = propertiesValues.get("duration");
		departure = propertiesValues.get("departure");
	}

	private HashMap<String, Integer> loadProperties(Properties props, String[] names) throws ConfigurationException {
		HashMap<String, Integer> propertiesValues = new HashMap<>();

		for (var name : names) {
			if (!props.containsKey(name)) throw new ConfigurationException("Missing " + name + " property");
			propertiesValues.put(name, Integer.parseInt(props.getProperty(name)));
		}

		return propertiesValues;
	}

	private void positiveValuesCheck(HashMap<String, Integer> properties) throws ConfigurationException {
		for (var p : properties.keySet()) {
			if (properties.get(p) <= 0) throw new ConfigurationException("Property " + p + " must be greater than 0");
		}
	}

	private boolean isDivisibleBy(int a, int b) {
		if (a % b != 0) return false;
		return true;
	}
}
