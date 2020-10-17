package duke.commands;

import duke.exceptions.EmptyContentForCommandException;
import duke.tasks.Task;
import duke.tasks.TaskList;
import duke.Ui;


/**
 * The command executes task adding.
 */
public class AddTaskCommand extends Command {
    Task newTask;
    TaskList tasks;

    /**
     * Constructs AddTaskCommand.
     * @param newTask the new task user created
     * @param tasks the task list to append the new task
     * @throws EmptyContentForCommandException if the task description is empty
     */
    public AddTaskCommand(Task newTask, TaskList tasks) throws EmptyContentForCommandException {
        this.newTask = newTask;
        this.tasks = tasks;
        if (this.newTask.getDescription().isEmpty() || this.newTask.getDescription() == null) {
            throw new EmptyContentForCommandException();
        }
    }

    /**
     * Executes task adding.
     * The successful message will be printed after successful adding.
     * @return
     */
    @Override
    public int execute() {
        this.tasks.add(this.newTask);
        Ui.printSuccessfulAddedMessage(this.newTask);
        return 1;
    }
}
