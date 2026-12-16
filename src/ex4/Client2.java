package ex4;

public class Client2 extends PersonFormatter {

	public String formatPerson(Person person) {
		return person.formalName();
	}
}
