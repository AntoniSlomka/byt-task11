package ex2;

/* Bad smells:
* 1. Speculative generality
* */

public class ConfigurationException extends Exception {
	//Removed unused variable

	public ConfigurationException() {
		super();
	}

	//Removed redundant constructors
	public ConfigurationException(String arg0) {
		super(arg0);
	}

}
