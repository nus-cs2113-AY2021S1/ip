package duke.commands;

import duke.tasks.TaskList;


public class PrintTaskListCommand extends Command {
    TaskList tasks;

    /**
     * @param tasks task list of duke
     */
    public PrintTaskListCommand(TaskList tasks) {
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        this.tasks.printTaskList();
    }
}
