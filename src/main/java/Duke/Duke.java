package Duke;

import java.util.Scanner;
import java.util.ArrayList;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Duke {
    public static ArrayList<Task> tasks = new ArrayList<>();


    public static void loadTaskFile() {
        try {
            readFile("data/duke.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Not found");
        }
    }

    private static void addTaskFromFile(String line){
        String desc;
        if(line.startsWith("[D]")){

            desc = line.split("[D]", 2)[1].substring(7);
            tasks.add( new Event(desc.split("///")[0], desc.split("///")[1]));
        } else if(line.startsWith("[T]")){
            desc = line.split("[T]", 2)[1].substring(7);
            tasks.add(new Todo(desc));
        } else if (line.startsWith("[E]")){

            desc = line.split("[E]", 2)[1].substring(7);
            tasks.add( new Event(desc.split("///")[0], desc.split("///")[1]));
        }
    }

    private static void readFile(String filePath) throws FileNotFoundException{
        File f = new File(filePath);
        Scanner s = new Scanner(f);
        while (s.hasNext()) {
            String line  = s.nextLine();
            if(line.startsWith("1")){
                addTaskFromFile(line.substring(2));
                tasks.get(tasks.size()-1).markAsDone();
            } else if (line.startsWith("0")){
                addTaskFromFile(line.substring(2));
            }
        }

    }

    private static void saveTasksToFile(String filepath){
        try {
            saveFile(filepath);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void saveFile(String filePath) throws IOException {
        FileWriter fw = new FileWriter(filePath);
        for (int i = 0; i < tasks.size(); i++) {
            Task taskToAdd = tasks.get(i);
            String done;
            if (taskToAdd.GetisDone()){
                done = "1 ";
            } else {
                done = "0 ";
            }
            String taskType = taskToAdd.getTaskType();
            switch (taskType) {
                case "[D]", "[E]" -> fw.write(done + taskToAdd.getTaskType() + taskToAdd.getDescription() + "///"
                        + taskToAdd.getBy() + System.lineSeparator());
                case "[T]" -> fw.write(done + taskToAdd.getTaskType() + taskToAdd.getDescription()
                        + System.lineSeparator());
            }

        }

        fw.close();
    }

    public static void main(String[] args) {
        loadTaskFile();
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
        saveTasksToFile("data/duke.txt");
        System.out.println(outro);
        System.out.println(dashes);
    }
}
