package duke.tasks;

/**
 * Represents the deadline, which has due.
 */
public class Deadline extends Task{
	protected String by;

	/**
	 *
	 * @param description
	 * @param by the due time of the task
	 */
	public Deadline(String description, String by) {
		super(description);
		this.by = by;
	}

	public String getBy() {
		return by;
	}


	@Override
	public String toString() {
		return "[D]" + super.toString() + String.format(" (by: %s)",this.getBy());
	}
}
