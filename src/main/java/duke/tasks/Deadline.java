package duke.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * Represents the deadline, the task that need to be done before a specific date/time.
 */
public class Deadline extends Task{
	private String by;

	/**
	 * Constructs Deadline object.
	 * @param description description about the task
	 * @param by the due time of the task
	 */
	public Deadline(String description, String by) {
		super(description);
		this.by = by;
		this.parseDate();
	}

	private void parseDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		try {
			this.datetime = LocalDate.parse(this.by, formatter);
		} catch (Exception e) {
			this.datetime = null;
		}
	}

	/**
	 * Returns by attribute.
	 * @return this.by
	 */
	public String getBy() {
		return by;
	}

	/**
	 * Returns string-formatted Deadline, with [D] at the beginning and due-date at the end.
	 * @return formattedString
	 */
	@Override
	public String toString() {
		String formattedString;
		String by = (this.datetime != null) ? this.datetime.format(DateTimeFormatter.ofPattern("MMM d yyyy")) : this.getBy();
		formattedString = "[D]" + super.toString() + String.format(" (by: %s)", by);
		return formattedString;
	}
}
