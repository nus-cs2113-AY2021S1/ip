package duke.commands;

import duke.Ui;
import duke.exceptions.NoSuchTaskException;
import duke.tasks.Task;
import duke.tasks.TaskList;


/**
 * The command object to delete task.
 */
public class DeleteTaskCommand extends Command{
    int taskId;
    TaskList tasks;

    /**
     * @param tasks task list
     * @param taskId index of the element to remove
     */
    public DeleteTaskCommand(TaskList tasks, int taskId) {
        this.taskId = taskId;
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        try {
            Task deletedTask = this.tasks.DeleteTask(this.taskId);
            Ui.printSuccessDeleteMessage(deletedTask, this.tasks.getTasksArrayLength());
        } catch (NoSuchTaskException e) {
            System.out.printf("There is no task with the index %d", this.taskId);
        }
    }

}
