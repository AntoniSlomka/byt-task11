package ex4;// The ex4.Person class has multiple clients, but all of the clients are in
// one file for convenience.  Imagine them as non-test methods in separate 
// client classes.

import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.io.*;

public class PersonClientsTest {

	@Test
	public void testClients() throws IOException {
		Client1 c1 = new Client1();
		Client2 c2 = new Client2();
		Client3 c3 = new Client3();
		Client4 c4 = new Client4();
		Person bobSmith = new Person("Smith", "Bob", null);
		Person jennyJJones = new Person("Jones", "Jenny", "J");

		StringWriter out = new StringWriter();
		c1.writePerson(out, bobSmith);
		assertEquals("Bob Smith", out.toString());

		out = new StringWriter();
		c1.writePerson(out, jennyJJones);
		assertEquals("Jenny J Jones", out.toString());

		assertEquals("Smith, Bob", c2.formatPerson(bobSmith));
		assertEquals("Jones, Jenny J", c2.formatPerson(jennyJJones));

		out = new StringWriter();
		c3.writePerson(out, bobSmith);
		assertEquals("Smith, Bob", out.toString());

		out = new StringWriter();
		c3.writePerson(out, jennyJJones);
		assertEquals("Jones, Jenny J", out.toString());

		assertEquals("Smith, Bob", c4.formatPerson(bobSmith));
		assertEquals("Jones, Jenny J", c4.formatPerson(jennyJJones));
	}
}
