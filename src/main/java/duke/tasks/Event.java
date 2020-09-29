package duke.tasks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Event extends Task{
	private String period;
	private LocalDate datetime = null;

	public Event(String description, String period) {
		super(description);
		this.period = period;
		this.parseDate();
	}

	public String getPeriod() {
		return period;
	}


	private void parseDate() {
		try {
			this.datetime = LocalDate.parse(this.period);
		} catch (Exception e) {
			this.datetime = null;
		}
	}


	@Override
	public String toString() {
		String at = (this.datetime != null) ? this.datetime.format(DateTimeFormatter.ofPattern("MMM d yyyy")) : this.getPeriod();
		return "[E]" + super.toString() + String.format(" (at: %s)", at);
	}
}
