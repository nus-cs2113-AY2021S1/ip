package duke.commands;

import duke.tasks.TaskList;


/**
 * The class represents command to print the whole task list.
 */
public class PrintTaskListCommand extends Command {
    TaskList tasks;

    /**
     * Constructs PrintTaskListCommand object.
     * @param tasks task list to print
     */
    public PrintTaskListCommand(TaskList tasks) {
        this.tasks = tasks;
    }

    /**
     * Executes the command to print the task list.
	 * @return
	 */
    @Override
    public int execute() {
        this.tasks.printTaskList();
        return 1;
    }
}
