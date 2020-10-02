package duke.commands;

import duke.Ui;
import duke.tasks.TaskList;


/**
 * The command to set certain task as "done" status.
 */
public class SetTaskDoneCommand extends Command{
    TaskList tasks;
    int taskIndex;

    /**
     * Constructs new SetTaskDoneCommand object.
     * @param tasks task list to manipulate
     * @param taskIndex index of element to set (starting from 1)
     */
    public SetTaskDoneCommand(TaskList tasks, int taskIndex) {
        this.tasks = tasks;
        this.taskIndex = taskIndex;
    }

    /**
     * Executes the command.
     */
    @Override
    public void execute() {
        try {
            this.tasks.setTaskDone(taskIndex - 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(Ui.SEPARATOR);
            System.out.printf("Task %d is not in the list.\n", this.taskIndex);
            System.out.println(Ui.SEPARATOR);
        }
    }
}
