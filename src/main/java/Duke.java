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

        Scanner scanner = new Scanner(System.in);
        String userInputSentence;

        while (true) {
            userInputSentence = scanner.nextLine();
            if (userInputSentence.toLowerCase().equals(TERMINATION_SIGNAL)){
                exit();
            } else if (userInputSentence.toLowerCase().equals(LIST_PRINT_COMMAND)) {
                printTaskList();
            } else if (userInputSentence.length()>=4 && userInputSentence.substring(0,4).equals(SET_TASK_DONE_COMMAND)) {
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
            } else {
                tasks[inputStoredIndex] = new Task(userInputSentence);
                inputStoredIndex++;
                System.out.println(String.format("%s\nadded: %s\n%s", SEPARATOR, userInputSentence, SEPARATOR));
            }
        }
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
        for (Task task: tasks) {
            if (task==null) {
                break;
            } else {
                System.out.println(String.format("%d.[%s] %s", taskId, task.getStatusIcon(),task.description));
                taskId++;
            }
        }
        System.out.println(SEPARATOR);
    }
}
