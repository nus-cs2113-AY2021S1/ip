package duke.commands;

import duke.exceptions.EmptyContentForAddTaskCommandException;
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
     * @throws EmptyContentForAddTaskCommandException if the task description is empty
     */
    public AddTaskCommand(Task newTask, TaskList tasks) throws EmptyContentForAddTaskCommandException {
        this.newTask = newTask;
        this.tasks = tasks;
        if (this.newTask.getDescription().isEmpty() || this.newTask.getDescription() == null) {
            throw new EmptyContentForAddTaskCommandException();
        }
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
