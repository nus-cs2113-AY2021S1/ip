package duke;

import duke.commands.Command;
import duke.exceptions.EmptyContentForAddTaskCommandException;
import duke.exceptions.UnknownCommandException;
import duke.tasks.*;
import duke.commands.CommandWords;

import java.util.Scanner;


/**
 * The class dealing with user-interface, such as print messages.
 */
public class Ui {
	public static final String SEPARATOR = "____________________________________________________________";
	private Storage storage;
	private TaskList tasks;
	private enum TaskType {
		TODO, TASK, EVENT, DEADLINE
	}

	protected static void printLogo(){
		String logo = " ____        _        \n"
				+ "|  _ \\ _   _| | _____ \n"
				+ "| | | | | | | |/ / _ \\\n"
				+ "| |_| | |_| |   <  __/\n"
				+ "|____/ \\__,_|_|\\_\\___|\n";
		System.out.println("Hello from\n" + logo);
	}

	public Ui(String filePath) {
		this.storage = new Storage(filePath);
		this.tasks = this.storage.getReadTaskList();
	}

	public static void greet(){
		String greeting = "Hello! I'm Duke\nWhat can I do for you?";

		System.out.println(SEPARATOR);
		System.out.println(greeting);
		System.out.println(SEPARATOR);
	}

	protected void takeInput(){
		Scanner scanner = new Scanner(System.in);
		String userInputSentence;

		while (true) {
			userInputSentence = scanner.nextLine();
			Parser parse = new Parser(this.tasks);
			try {
				Command parsedCommand = parse.parseCommand(userInputSentence);
				parsedCommand.execute();
			} catch (UnknownCommandException e) {
				printWrongCommandErrorMessage();
			}
		}
	}

	private void executeTaskAddingCommand(String userInputSentence) throws EmptyContentForAddTaskCommandException, UnknownCommandException{
		boolean isAddTodo = userInputSentence.length() >= CommandWords.ADD_TODO_COMMAND.length() &&
				userInputSentence.substring(0, CommandWords.ADD_TODO_COMMAND.length()).equals(CommandWords.ADD_TODO_COMMAND);
		boolean isAddDeadline = userInputSentence.length() >= CommandWords.ADD_DEADLINE_COMMAND.length() &&
				userInputSentence.substring(0, CommandWords.ADD_DEADLINE_COMMAND.length()).equals(CommandWords.ADD_DEADLINE_COMMAND);
		boolean isAddEvent = userInputSentence.length() >= CommandWords.ADD_EVENT_COMMAND.length() &&
				userInputSentence.substring(0, CommandWords.ADD_EVENT_COMMAND.length()).equals(CommandWords.ADD_EVENT_COMMAND);

		TaskType taskTypeToAdd = TaskType.TASK;
		if (isAddTodo) {
			taskTypeToAdd = TaskType.TODO;
		} else if (isAddDeadline) {
			taskTypeToAdd = TaskType.DEADLINE;
		} else if (isAddEvent) {
			taskTypeToAdd = TaskType.EVENT;
		} else {
			throw new UnknownCommandException();
		}
		try {
			switch (taskTypeToAdd) {
				case TODO: {
					String description = userInputSentence.substring(CommandWords.ADD_TODO_COMMAND.length());
					if (description == null || description.equals("")) {
						throw new EmptyContentForAddTaskCommandException();
					}
					this.tasks.add(new Todo(description));
					printSuccessfulAddedMessage();
					break;
				}
				case DEADLINE: {
					String[] splitCommands = userInputSentence.substring(CommandWords.ADD_DEADLINE_COMMAND.length()).split("/by ");
					tasks.add(new Deadline(splitCommands[0], splitCommands[1]));
					printSuccessfulAddedMessage();
					break;
				}
				case EVENT: {
					String[] splitCommands = userInputSentence.substring(CommandWords.ADD_EVENT_COMMAND.length()).split("/at ");
					tasks.add(new Event(splitCommands[0], splitCommands[1]));
					printSuccessfulAddedMessage();
					break;
				}
				default: {
					/* If the user doesn't specify the task type to add, the reminder will be given. */
					System.out.println(SEPARATOR);
					System.out.println("Please specify the task type.");
					System.out.println(SEPARATOR);
				}
			}
		} catch (IndexOutOfBoundsException e) {
			System.out.println(SEPARATOR);
			System.out.println("Wrong syntax for commands.");
			System.out.println(SEPARATOR);
		}
	}

	private  void printSuccessfulAddedMessage() {
		System.out.println(SEPARATOR);
		System.out.println("Got it. I've added this task: ");
		System.out.println(tasks.getTasksArrayLength());
		System.out.printf("Now you have %d tasks in the list.\n", Task.getNumTotalTasks());
		System.out.println(SEPARATOR);
	}
	public static void sayGoodbye(){
		String goodbyeWords = "Bye. Hope to see you again soon!";

		System.out.println(SEPARATOR);
		System.out.println(goodbyeWords);
		System.out.println(SEPARATOR);
	}

	public static void printSuccessDeleteMessage(Task task, int newSize) {
		System.out.println(Ui.SEPARATOR);
		System.out.println("Noted. I've removed this task: ");
		System.out.println(task);
		System.out.printf("Now you have %d tasks in the list.\n", newSize);
		System.out.println(Ui.SEPARATOR);
	}

	static void printWrongCommandErrorMessage() {
		System.out.println(SEPARATOR);
		System.out.println("☹ OOPS!!! I'm sorry, but I don't know what that means :-(");
		System.out.println(SEPARATOR);
	}
}
