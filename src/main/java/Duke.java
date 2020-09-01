import java.lang.System;
import java.util.Scanner;

public class Duke {
    private static final String SEPARATOR = "____________________________________________________________";
    private static Task[] tasks = new Task[100];  // maximum number of stored tasks = 100
    private static int inputStoredIndex = 0;

    public static void main(String[] args) {
        printLogo();
        greet();
        echo();
    }

    public static void printLogo(){
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);
    }

    public static void greet(){
        String greeting = "Hello! I'm Duke\nWhat can I do for you?";

        System.out.println(SEPARATOR);
        System.out.println(greeting);
        System.out.println(SEPARATOR);
    }

    public static void echo(){
        final String TERMINATION_SIGNAL = "bye";
        final String LIST_PRINT_COMMAND = "list";
        final String SET_TASK_DONE_COMMAND = "done";
        final String ADD_TODO_COMMAND = "todo";
        final String ADD_DEADLINE_COMMAND = "deadline";
        final String ADD_EVENT_COMMAND = "event";

        Scanner scanner = new Scanner(System.in);
        String userInputSentence;

        while (true) {
            userInputSentence = scanner.nextLine();
            if (userInputSentence.toLowerCase().equals(TERMINATION_SIGNAL)){
                exit();
            } else if (userInputSentence.toLowerCase().equals(LIST_PRINT_COMMAND)) {
                printTaskList();
            } else if (userInputSentence.length()>=SET_TASK_DONE_COMMAND.length() &&
                    userInputSentence.substring(0,SET_TASK_DONE_COMMAND.length()).equals(SET_TASK_DONE_COMMAND)) {
                String[] splitCommand = userInputSentence.split(" ");
                Integer setTaskId = Integer.valueOf(splitCommand[1]);
                try {
                    Task targetTask = tasks[setTaskId-1];
                    targetTask.setDone();
                    System.out.println(SEPARATOR);
                    System.out.printf("Nice! I've marked this task as done: \n[%s] %s\n",
                            targetTask.getStatusIcon(),targetTask.description);
                    System.out.println(SEPARATOR);
                }
                catch (NullPointerException e) {
                    System.out.printf("Task %d does not exist.\n",setTaskId);
                }
            } else if (userInputSentence.length()>=ADD_TODO_COMMAND.length() &&
                    userInputSentence.substring(0,ADD_TODO_COMMAND.length()).equals(ADD_TODO_COMMAND)) {
                String description = userInputSentence.substring(ADD_TODO_COMMAND.length());
                tasks[inputStoredIndex] = new Todo(description);

                printSuccessfulAddedMessage();

                inputStoredIndex++;
            } else if (userInputSentence.length()>=ADD_DEADLINE_COMMAND.length() &&
                    userInputSentence.substring(0,ADD_DEADLINE_COMMAND.length()).equals(ADD_DEADLINE_COMMAND)) {
                String[] splitCommands = userInputSentence.substring(ADD_DEADLINE_COMMAND.length()).split("/by ");
                tasks[inputStoredIndex] = new Deadline(splitCommands[0],splitCommands[1]);

                printSuccessfulAddedMessage();

                inputStoredIndex++;
            } else if (userInputSentence.length()>=ADD_EVENT_COMMAND.length() &&
                    userInputSentence.substring(0,ADD_EVENT_COMMAND.length()).equals(ADD_EVENT_COMMAND)) {
                String[] splitCommands = userInputSentence.substring(ADD_EVENT_COMMAND.length()).split("/at ");
                tasks[inputStoredIndex] = new Event(splitCommands[0],splitCommands[1]);

                printSuccessfulAddedMessage();

                inputStoredIndex++;
            } else {
                tasks[inputStoredIndex] = new Task(userInputSentence);
                inputStoredIndex++;
                System.out.println(String.format("%s\nadded: %s\n%s", SEPARATOR, userInputSentence, SEPARATOR));
            }
        }
    }

    private static void printSuccessfulAddedMessage() {
        System.out.println(SEPARATOR);
        System.out.println("Got it. I've added this task: ");
        System.out.println(tasks[inputStoredIndex]);
        System.out.printf("Now you have %d tasks in the list.\n",Task.getNumTotalTasks());
        System.out.println(SEPARATOR);
    }

    public static void sayGoodbye(){
        String goodbyeWords = "Bye. Hope to see you again soon!";

        System.out.println(SEPARATOR);
        System.out.println(goodbyeWords);
        System.out.println(SEPARATOR);
    }

    public static void exit() {
        sayGoodbye();
        System.exit(0);
    }

    public static void printTaskList() {
        int taskId = 1;

        System.out.println(SEPARATOR);
        System.out.println("Here are the tasks in your list:");

        for (Task task: tasks) {
            if (task==null) {
                break;
            } else {
                System.out.printf("%d.%s\n", taskId, task);
                taskId++;
            }
        }

        System.out.println(SEPARATOR);
    }
}
