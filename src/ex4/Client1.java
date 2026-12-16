package ex4;

import java.io.*;

public class Client1 extends PersonWriter {
	public void writePerson(Writer out, Person person) throws IOException {
		out.write(person.fullName());
	}
}
