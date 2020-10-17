package duke;

import duke.commands.Command;
import duke.exceptions.EmptyContentForCommandException;
import duke.exceptions.UnknownCommandException;
import duke.tasks.Task;
import duke.tasks.TaskList;
import java.util.Scanner;


/**
 * The class dealing with user-interface.
 */
public class Ui {
	public static final String SEPARATOR = "____________________________________________________________";
	private Storage storage;
	private TaskList tasks;

	protected static void printLogo(){
		String logo = " ____        _        \n"
				+ "|  _ \\ _   _| | _____ \n"
				+ "| | | | | | | |/ / _ \\\n"
				+ "| |_| | |_| |   <  __/\n"
				+ "|____/ \\__,_|_|\\_\\___|\n";
		System.out.println("Hello from\n" + logo);
	}

	/**
	 * Constructs new Ui object.
	 * @param filePath the path of storage file
	 */
	public Ui(String filePath) {
		this.storage = new Storage(filePath);
		this.tasks = this.storage.getReadTaskList();
	}

	protected static void printGreetMessage(){
		String greeting = "Hello! I'm Duke\nWhat can I do for you?";

		System.out.println(SEPARATOR);
		System.out.println(greeting);
		System.out.println(SEPARATOR);
	}

	/**
	 * takes the user input from command-line continuously until the exit command.
	 */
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
			} catch (EmptyContentForCommandException e) {
				printEmptyContentErrorMessage();
			} catch (NullPointerException e) {  // when parser returns null
				continue;
			}
			this.storage.WriteTaskListToFile(this.tasks);
		}
	}


	/**
	 * Prints farewell message, but it does not terminate the program.
	 */
	public static void sayGoodbye(){
		String goodbyeWords = "Bye. Hope to see you again soon!";

		System.out.println(SEPARATOR);
		System.out.println(goodbyeWords);
		System.out.println(SEPARATOR);
	}


	/**
	 * Prints message showing the task is successfully added.
	 * @param task new task that has been just added
	 */
	public static void printSuccessfulAddedMessage(Task task) {
		System.out.println(SEPARATOR);
		System.out.println("Got it. I've added this task: ");
		System.out.println(task);
		System.out.printf("Now you have %d tasks in the list.\n", Task.getNumTotalTasks());
		System.out.println(SEPARATOR);
	}


	/**
	 * Prints message showing the task is successfully deleted.
	 * @param task the task just deleted
	 * @param newSize the new size of the task list
	 */
	public static void printSuccessDeleteMessage(Task task, int newSize) {
		System.out.println(Ui.SEPARATOR);
		System.out.println("Noted. I've removed this task: ");
		System.out.println(task);
		System.out.printf("Now you have %d tasks in the list.\n", newSize);
		System.out.println(Ui.SEPARATOR);
	}

	/**
	 * Prints error message when the command is wrong.
	 */
	static void printWrongCommandErrorMessage() {
		System.out.println(SEPARATOR);
		System.out.println("☹ OOPS!!! I'm sorry, but I don't know what that means :-(");
		System.out.println(SEPARATOR);
	}

	/**
	 * Prints the error message when the description is empty.
	 */
	static void printEmptyContentErrorMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, the content seems empty.");
		System.out.println(SEPARATOR);
	}

	/**
	 * Prints the message showing the time is missing.
	 */
	static void printMissingTimeErrorMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, please specify the time correctly.");
		System.out.println(SEPARATOR);
	}

	/**
	 * Prints the message showing the index is invalid.
	 */
	static void printInvalidIndexMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, please provide the index correctly.");
		System.out.println(SEPARATOR);
	}

	/**
	 * Prints the message showing the argument is empty.
	 */
	static void printEmptyArgumentMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, the arguments for this command cannot be empty.");
		System.out.println(SEPARATOR);
	}

	/**
	 * Prints the message showing the Date-time given is in wrong format.
	 */
	static void printInvalidDatetimeMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, please give the date time in yyyy-mm-dd. (Two digits for day)");
		System.out.println(SEPARATOR);
	}
}
