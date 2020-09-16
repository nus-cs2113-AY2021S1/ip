package Duke;

import java.util.Scanner;
import java.util.ArrayList;



public class Duke {

    public static ArrayList<Task> tasks = new ArrayList<>();
    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);
        String dashes = "____________________________________________________________";

        String intro = "Hello! I'm Duke.Duke\nWhat can I do for you?";
        System.out.println(intro);
        System.out.println(dashes);


        String[] List2 = new String[100];
        int Count = 0;
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line;

            line = sc.nextLine();
            try {
                if (line.equals("bye")) {
                    break;
                }
                if (line.equals("list")) {
                    System.out.println(dashes);
                    System.out.println("Here are the tasks in your list:");

                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + "." + tasks.get(i).getDescription());
                    }
                    System.out.println(dashes);
                } else if (line.split(" ")[0].equals("done")) {
                    int c = Integer.parseInt(line.split(" ")[1]);
                    tasks.get(c-1).markAsDone();
                    System.out.println("Nice! I've marked this task as done: ");
                    System.out.println((c) + "." + tasks.get(c-1).getDescription());
                } else {
                    System.out.println(dashes);
                    String desc;
                    Task t;
                    switch (line.split(" ")[0]) {
                        case "todo":
                            if (line.split(" ", 2).length < 2) {
                                throw new DukeException("☹ OOPS!!! The description of a todo cannot be empty.");
                            }
                            desc = line.split(" ", 2)[1];
                            t = new Todo(desc);
                            tasks.add(t);
                            break;
                        case "deadline":
                            if (line.split(" ", 2).length < 2) {
                                throw new DukeException("☹ OOPS!!! The description of a deadline cannot be empty.");
                            }
                            desc = line.split(" ", 2)[1];
                            t = new Deadline(desc.split("/by")[0], desc.split("/by")[1]);
                            tasks.add(t);
                            break;
                        case "event":
                            if (line.split(" ", 2).length < 2) {
                                throw new DukeException("☹ OOPS!!! The description of a event cannot be empty.");
                            }
                            desc = line.split(" ", 2)[1];


                            t = new Event(desc.split("/at")[0], desc.split("/at")[1]);
                            tasks.add(t);
                            break;
                        case "delete":
                            if (line.split(" ", 2).length < 2) {
                                throw new DukeException("☹ OOPS!!! The description of a delete cannot be empty.");
                            }
                            desc = line.split(" ", 2)[1];

                            try {
                                int TaskNo = Integer.parseInt(desc);
                                if(TaskNo > tasks.size() ){
                                        throw new DukeException("Integer greater than task list");
                                    }
                                System.out.println("Noted I have removed this task!");
                                System.out.println("\t"+tasks.get(TaskNo-1).getDescription());
                                tasks.remove(TaskNo-1);
                                System.out.println("Now you have " + tasks.size() + " task in the list.");
                                continue;
                            }catch (DukeException e) {
                                System.out.println("OOPS! Invalid task to delete!");
                            }
                            break;
                        default:
                            throw new DukeException("☹ OOPS!!! I'm sorry, but I don't know what that means :-(");
                    }
                    System.out.println("Got it. I've added this task:");
                    System.out.println("  " + desc);
                    System.out.println("Now you have " + tasks.size() + " tasks in the list.");
                    System.out.println(dashes);
                }
            } catch (DukeException e) {
                System.out.println(e.getMessage());
                System.out.println(dashes);
            }

        }


        String outro = "Bye. Hope to see you again soon!";
        System.out.println(outro);
        System.out.println(dashes);
    }
}
