package duke.commands;

import duke.Ui;
import duke.exceptions.EmptyArgumentException;
import duke.exceptions.InvalidIndexException;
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
     * @param taskId index of the element to remove in string
     * @throws EmptyArgumentException if taskID is not specified
     * @throws InvalidIndexException if taskID cannot be parsed to Integer
     */
    public DeleteTaskCommand(TaskList tasks, String taskId) throws EmptyArgumentException, InvalidIndexException {
        if (taskId.isEmpty() || taskId == null) {
            throw new EmptyArgumentException();
        }
        try {
            this.taskId = Integer.parseInt(taskId);
        } catch (Exception e) {
            throw new InvalidIndexException();
        }
        this.tasks = tasks;
    }

    /**
     * Executes task deletion.
     * <p>Successful deletion message will be printed if the operation is successful. If the
     * task id is not found, error message will be printed.</p>
	 */
    @Override
    public int execute() {
        try {
            Task deletedTask = this.tasks.DeleteTask(this.taskId);
            Ui.printSuccessDeleteMessage(deletedTask, this.tasks.getTasksArrayLength());
        } catch (NoSuchTaskException e) {
            System.out.println(Ui.SEPARATOR);
            System.out.printf("There is no task with the index %d\n", this.taskId);
            System.out.println(Ui.SEPARATOR);
            return 0;
        }
        return 1;
    }

}
