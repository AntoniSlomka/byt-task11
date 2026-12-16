package ex4;

public class Person {
	public String last;

	public String first;

	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}
	// Moved the formatting of the strings from the client classes to the Person class
	public String fullName() {
		return first + middlePart(" ", "") + " " + last;
	}
	public String formalName() {
		return last + ", " + first + middlePart(" ", "");
	}

	private String middlePart(String before, String after) {
		return middle == null ? "" : before + middle + after;
	}
}