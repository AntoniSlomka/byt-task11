package ex1;

/* Bad smells:
* 1. Long method, Long parameter list - extracted clip and withinTolerance methods,
* extracted the clipLimit and delta fields (Changed the signature of the match method)
* 2. Method changes the passed value even though the name suggests it is read only
* */

public class Matcher {
	private int clipLimit;
	private int delta;

    public Matcher(int clipLimit, int delta) {
        this.clipLimit = clipLimit;
        this.delta = delta;
    }
	// Moved the parameters that don't change for the Mather to the constructor
    public boolean match(int[] expected, int[] actual) {
		if (expected.length != actual.length) {
			return false;
		}
		for (int i = 0; i < actual.length; i++) {
			// Extracted the tolerance check and clipping to a separate method
			// Modified the clipping so that it doesn't change the passed list
			if (!withinTolerance(expected[i], clip(actual[i]))) {
				return false;
			}
		}
		return true;
	}

	private int clip(int value) {
		return Math.min(value, clipLimit);
	}

	private boolean withinTolerance(int expected, int actual) {
		return Math.abs(expected - actual) <= delta;
	}
}