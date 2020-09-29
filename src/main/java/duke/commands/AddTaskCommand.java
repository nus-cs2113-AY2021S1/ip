package duke.commands;

import duke.tasks.Task;
import duke.tasks.TaskList;
import duke.Ui;


/**
 * Executes task adding to task list.
 */
public class AddTaskCommand extends Command{
    Task newTask;
    TaskList tasks;

    /**
     * @param newTask the new task user created
     * @param tasks task list
     */
    public AddTaskCommand(Task newTask, TaskList tasks) {
        this.newTask = newTask;
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        this.tasks.add(this.newTask);
        Ui.printSuccessfulAddedMessage(this.newTask);
    }
}
