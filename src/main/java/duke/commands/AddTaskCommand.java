package duke.commands;

import duke.tasks.Task;
import duke.tasks.TaskList;

public class AddTodoCommand extends Command{
    Task newTask;
    TaskList tasks;

    public AddTodoCommand(Task newTask, TaskList tasks) {
        this.newTask = newTask;
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        this.tasks.add(this.newTask);
    }
}
