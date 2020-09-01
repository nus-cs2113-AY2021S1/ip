import java.util.Arrays;
import java.util.Scanner;

public class Duke {
    public static String indentLine = "----------------------------------------";

    public static void enterGreet() {
        System.out.println(indentLine);
        System.out.println("Hello! I'm Duke\n" + "What can I do for you?\n");
        System.out.println(indentLine);
    }
    public static void farewellGreet() {
        System.out.println("Bye. Hope to see you again soon!\n");
        System.out.println(indentLine);
    }

    public static void addList(Task[] tasks, String line, int numberOfTasks) {
        System.out.println(indentLine);

        //input[0] = command by user, input[1] = task
        String[] input = line.split(" ",2);
        if (input[0].equals("todo")) {
            System.out.println("Got it. I've added this task:");
            tasks[numberOfTasks-1] = new Todo(input[1]);
            System.out.println("  " + tasks[numberOfTasks-1]);
        } else {
            System.out.println("added: " + input[1]);
        }
        System.out.println("Now you have "+ numberOfTasks + " in this list.");

        System.out.println(indentLine);
    }

    public static void markAsDone(Task[] tasks, String input) {
        System.out.println(indentLine);

        System.out.println("Nice! I've marked this task as done: ");
        int taskIndex = Integer.parseInt(input);
        tasks[taskIndex-1].markAsDone();

        System.out.println(indentLine);
    }

    public static void displayList(Task[] tasks) {
        System.out.println(indentLine);

        System.out.println("Here are the tasks in your list:");
        int taskIndex = 1;
        for (Task task: tasks) {
            System.out.println(taskIndex + ". " + task);
            taskIndex++;
        }

        System.out.println(indentLine);
    }

    public static void executeCommand() {
        Scanner in = new Scanner(System.in);
        Task[] tasks = new Task[100];
        String line = in.nextLine();
        String[] command = line.split(" ",2);
        int numberOfTasks = 1;
        //Process command-line input
        while (!command[0].equals("bye")) {
            switch(command[0]) {
            case "list":
                displayList(Arrays.copyOf(tasks,numberOfTasks));
                break;
            case "done":
                markAsDone(tasks,command[1]);
                break;
            case "todo":
                addList(tasks,line,numberOfTasks);
                break;
            default:
                addList(tasks,line,numberOfTasks);
                break;
            }
            line = in.nextLine();
        }
        System.out.println(indentLine);
    }

    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);

        //Greets the user upon entering
        enterGreet();

        //Level-3
        executeCommand();

        //Displays exit message
        farewellGreet();
    }
}
