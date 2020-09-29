package duke.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * Represents event, which has the datetime to happen.
 */
public class Event extends Task{
	private String period;

	/**
	 *
	 * @param description
	 * @param period when the event will occur
	 */
	public Event(String description, String period) {
		super(description);
		this.period = period;
		this.parseDate();
	}

	public String getPeriod() {
		return period;
	}


	private void parseDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		try {
			this.datetime = LocalDate.parse(this.period, formatter);
		} catch (Exception e) {
			this.datetime = null;
		}
	}


	@Override
	public String toString() {
		String at = (this.datetime != null) ? this.datetime.format(DateTimeFormatter.ofPattern("MMM-d-yyyy")) : this.getPeriod();
		return "[E]" + super.toString() + String.format(" (at: %s)", at);
	}
}
