package duke.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * The class for event, the task that start at a specific time and ends at a specific time
 */
public class Event extends Task{
	private String period;

	/**
	 * Constructs Event class.
	 * @param description the description of the event
	 * @param period the time when event occurs, in the exact form of yyyy-MM-dd
	 */
	public Event(String description, String period) {
		super(description);
		this.period = period;
		this.parseDate();
	}

	/**
	 * Returns the period attribute.
	 * @return this.period
	 */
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


	/**
	 * Changes the event to string format, with [E] at the beginning and event-time at the end.
	 * @return formattedString
	 */
	@Override
	public String toString() {
		String formattedString;
		String at = (this.datetime != null) ? this.datetime.format(DateTimeFormatter.ofPattern("MMM-d-yyyy")) : this.getPeriod();
		formattedString = "[E]" + super.toString() + String.format(" (at: %s)", at);
		return formattedString;
	}
}
