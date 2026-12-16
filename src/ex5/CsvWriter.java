package ex5;

import java.util.StringJoiner;

public class CsvWriter {

	public void write(String[][] lines) {
		System.out.print(format(lines));
	}

	public String format(String[][] lines) {
		StringBuilder sb = new StringBuilder();
		for (String[] fields : lines)
			sb.append(formatLine(fields)).append(System.lineSeparator());
		return sb.toString();
	}

	private String formatLine(String[] fields) {
		StringJoiner line = new StringJoiner(",");
		for (String field : fields)
			line.add(formatField(field));
		return line.toString();
	}

	private String formatField(String field) {
		return needsQuoting(field) ? quote(field) : field;
	}

	private boolean needsQuoting(String field) {
		return field.contains(",") || field.contains("\"");
	}

	private String quote(String field) {
		return "\"" + field.replace("\"", "\"\"") + "\"";
	}
}