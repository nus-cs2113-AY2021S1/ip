package duke.commands;

/**
 * A class representing all commands of Duke.
 */
public abstract class Commands {
	final static String TERMINATION_SIGNAL = "bye";
	final static String LIST_PRINT_COMMAND = "list";
	final static String SET_TASK_DONE_COMMAND = "done";
	final static String ADD_TODO_COMMAND = "todo";
	final static String ADD_DEADLINE_COMMAND = "deadline";
	final static String ADD_EVENT_COMMAND = "event";
	final static String DELETE_COMMAND = "delete";

	public abstract void execute();
}
