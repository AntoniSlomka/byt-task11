package ex4;

import java.io.IOException;
import java.io.Writer;

public abstract class PersonWriter {
    public abstract void writePerson(Writer out, Person person) throws IOException;
}
