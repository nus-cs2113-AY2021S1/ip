package duke.commands;

import duke.tasks.Task;
import duke.tasks.TaskList;
import duke.Ui;

public class AddTaskCommand extends Command{
    Task newTask;
    TaskList tasks;

    public AddTaskCommand(Task newTask, TaskList tasks) {
        this.newTask = newTask;
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        this.tasks.add(this.newTask);
        Ui.printSuccessDeleteMessage(this.newTask, this.tasks.getTasksArrayLength());
    }
}
