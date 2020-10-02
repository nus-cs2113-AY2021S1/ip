package duke.commands;

import duke.Ui;
import duke.exceptions.NoSuchTaskException;
import duke.tasks.Task;
import duke.tasks.TaskList;


/**
 * The command to delete task.
 */
public class DeleteTaskCommand extends Command{
    int taskId;
    TaskList tasks;

    /**
     * Constructs DeleteTaskCommand.
     * @param tasks task list to manipulate
     * @param taskId index of the element to remove
     */
    public DeleteTaskCommand(TaskList tasks, int taskId) {
        this.taskId = taskId;
        this.tasks = tasks;
    }

    /**
     * Executes task deletion.
     * <p>Successful deletion message will be printed if the operation is successful. If the
     * task id is not found, error message will be printed.</p>
     */
    @Override
    public void execute() {
        try {
            Task deletedTask = this.tasks.DeleteTask(this.taskId);
            Ui.printSuccessDeleteMessage(deletedTask, this.tasks.getTasksArrayLength());
        } catch (NoSuchTaskException e) {
            System.out.println(Ui.SEPARATOR);
            System.out.printf("There is no task with the index %d\n", this.taskId);
            System.out.println(Ui.SEPARATOR);
        }
    }

}
