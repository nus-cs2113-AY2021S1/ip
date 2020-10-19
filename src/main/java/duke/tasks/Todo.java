package duke.tasks;


/**
 * The class represents todo class, the task without any date/time attached to it
 */
public class Todo extends Task {
	/**
	 * Constructs new Todo object.
	 * @param description description of the task
	 */
	public Todo(String description) {
		super(description);
	}

	/**
	 * Returns formatted string of the todo class, with [T] at the beginning.
	 * @return formatted string
	 */
	@Override
	public String toString() {
		return "[T]" + super.toString();
	}
}
