package duke.exceptions;


/**
 * The exception that is thrown when the user input does not contain description.
 * e.g. <code>todo     </code> (empty command keyword)
 */
public class EmptyContentForAddTaskCommandException extends Exception {
	public EmptyContentForAddTaskCommandException() {
		super();
	}
}
