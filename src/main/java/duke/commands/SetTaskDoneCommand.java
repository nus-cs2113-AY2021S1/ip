package duke.commands;

import duke.Ui;
import duke.exceptions.EmptyArgumentException;
import duke.exceptions.InvalidIndexException;
import duke.tasks.TaskList;


/**
 * The command to set certain task as "done" status.
 */
public class SetTaskDoneCommand extends Command{
    TaskList tasks;
    int taskId;

    /**
     * Constructs new SetTaskDoneCommand object.
     * @param tasks task list to manipulate
     */
    public SetTaskDoneCommand(TaskList tasks, String taskId) throws EmptyArgumentException, InvalidIndexException{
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
     * Executes the command.
	 */
    @Override
    public int execute() {
        try {
            this.tasks.setTaskDone(taskId - 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(Ui.SEPARATOR);
            System.out.printf("Task %d is not in the list.\n", this.taskId);
            System.out.println(Ui.SEPARATOR);
            return 0;
        }
        return 1;
    }
}
