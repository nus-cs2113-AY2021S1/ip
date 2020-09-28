package Duke;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {
    public static ArrayList<Task> tasks = new ArrayList<>();
    public String url;
    public Storage(String url) {
        this.url = url;
    }
    public ArrayList<Task> load() throws IOException {
        try {
            readFile(this.url);
        } catch (FileNotFoundException e) {
            System.out.println("Not found");
            Files.createDirectories(Paths.get(this.url.split("/", 2)[0]));
            System.out.println("Created Directory");

        }
        return (ArrayList<Task>) tasks;
    }
    public void save(ArrayList<Task> tasks) {
        this.tasks = tasks;
        saveTasksToFile(this.url);
    }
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

}
