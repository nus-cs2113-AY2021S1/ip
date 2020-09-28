package Duke;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class TaskList {
    public ArrayList<Task> tasks = new ArrayList<>();
    public TaskList(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public ArrayList<Task> get_tasks() {
        return this.tasks;
    }

    public TaskList() {
    }
}
