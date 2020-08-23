public class Duke {
    public static void enterGreet(String line) {
        System.out.println("Hello! I'm Duke\n" + "What can I do for you?\n");
        System.out.println(line);
    }
    public static void farewellGreet(String line) {
        System.out.println("Bye. Hope to see you again soon!\n");
        System.out.println(line);
    }

    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        String indentation = "----------------------------------------";
        System.out.println("Hello from\n" + logo);
        System.out.println(line);

        //Level-0
        enterGreet(indentation);
        farewellGreet(indentation);
    }
}
