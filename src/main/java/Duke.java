public class Duke {
    public static void main(String[] args) {
        // print logo
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);

        // config greeting and farewell words
        String separator = "____________________________________________________________";
        String greeting = "Hello! I'm Duke\nWhat can I do for you?";
        String farewell = "Bye. Hope to see you again soon!";

        // greeting and farewell
        System.out.println(separator);
        System.out.println(greeting);
        System.out.println(separator);
        System.out.println(farewell);
        System.out.println(separator);

    }
}
