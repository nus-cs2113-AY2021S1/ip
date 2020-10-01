package duke;

import duke.commands.Command;
import duke.exceptions.EmptyContentForAddTaskCommandException;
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

	/**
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
			} catch (EmptyContentForAddTaskCommandException e) {
				printEmptyContentErrorMessage();
			}
			this.storage.WriteTaskListToFile(this.tasks);
		}
	}


	public static void sayGoodbye(){
		String goodbyeWords = "Bye. Hope to see you again soon!";

		System.out.println(SEPARATOR);
		System.out.println(goodbyeWords);
		System.out.println(SEPARATOR);
	}


	public static void printSuccessfulAddedMessage(Task task) {
		System.out.println(SEPARATOR);
		System.out.println("Got it. I've added this task: ");
		System.out.println(task);
		System.out.printf("Now you have %d tasks in the list.\n", Task.getNumTotalTasks());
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

	static void printEmptyContentErrorMessage() {
		System.out.println(SEPARATOR);
		System.out.println("oops, the content seems empty.");
		System.out.println(SEPARATOR);
	}
}
