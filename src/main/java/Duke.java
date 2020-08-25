public class Duke {
    private static String separator = "____________________________________________________________";
    public static void main(String[] args) {
        printLogo();
        greet();
        sayGoodbye();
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
    public static void sayGoodbye(){
        String goodbyeWords = "Bye. Hope to see you again soon!";
        System.out.println(separator);
        System.out.println(goodbyeWords);
        System.out.println(separator);
    }
}
