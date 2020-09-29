package duke.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * Represents the deadline, which has due.
 */
public class Deadline extends Task{
	private String by;

	/**
	 *
	 * @param description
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

  
	public String getBy() {
		return by;
	}

	@Override
	public String toString() {
		String by = (this.datetime != null) ? this.datetime.format(DateTimeFormatter.ofPattern("MMM d yyyy")) : this.getBy();
		return "[D]" + super.toString() + String.format(" (by: %s)", by);
	}
}
