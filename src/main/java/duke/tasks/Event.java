package duke.tasks;


/**
 * Represents event, which has the datetime to happen.
 */
public class Event extends Task{
	protected String period;

	/**
	 *
	 * @param description
	 * @param period when the event will occur
	 */
	public Event(String description, String period) {
		super(description);
		this.period = period;
	}

	public String getPeriod() {
		return period;
	}


	@Override
	public String toString() {
		return "[E]" + super.toString() + String.format(" (at: %s)",this.getPeriod());
	}
}
