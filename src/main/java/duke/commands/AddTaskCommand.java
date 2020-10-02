package duke.commands;

import duke.tasks.Task;
import duke.tasks.TaskList;
import duke.Ui;


/**
 * The command executes task adding.
 */
public class AddTaskCommand extends Command{
    Task newTask;
    TaskList tasks;

    /**
     * Constructs AddTaskCommand.
     * @param newTask the new task user created
     * @param tasks the task list to append the new task
     */
    public AddTaskCommand(Task newTask, TaskList tasks) {
        this.newTask = newTask;
        this.tasks = tasks;
    }

    /**
     * Executes task adding.
     * The successful message will be printed after successful adding.
     */
    @Override
    public void execute() {
        this.tasks.add(this.newTask);
        Ui.printSuccessfulAddedMessage(this.newTask);
    }
}
