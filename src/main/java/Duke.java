import java.lang.System;
import java.util.Scanner;

public class Duke {
    private static String separator = "____________________________________________________________";
    private static String[] inputHistory = new String[100];  // maximum number of stored input history = 100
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
        System.out.println(separator);
        System.out.println(greeting);
        System.out.println(separator);
    }
    public static void echo(){
        String terminationSignal = "bye";
        String listPrintCommand = "list";
        Scanner scanner = new Scanner(System.in);
        String userInputSentence;
        while (true) {
            userInputSentence = scanner.nextLine();
            if (userInputSentence.toLowerCase().equals(terminationSignal)){
                exit();
            } else if (userInputSentence.toLowerCase().equals(listPrintCommand)) {
                printInputHistory();
            } else {
                inputHistory[inputStoredIndex] = userInputSentence;
                inputStoredIndex++;
                System.out.printf(String.format("%s\nadded: %s\n%s\n", separator, userInputSentence, separator));
            }
        }
    }
    public static void sayGoodbye(){
        String goodbyeWords = "Bye. Hope to see you again soon!";
        System.out.println(separator);
        System.out.println(goodbyeWords);
        System.out.println(separator);
    }
    public static void exit() {
        sayGoodbye();
        System.exit(0);
    }
    public static void printInputHistory() {
        int historyId = 1;
        System.out.println(separator);
        for (String record: inputHistory) {
            if (record==null) {
                break;
            } else {
                System.out.printf(String.format("%d. %s\n", historyId, record));
                historyId++;
            }
        }
        System.out.println(separator);
    }
}
