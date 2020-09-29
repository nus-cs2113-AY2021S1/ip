package duke.commands;

import duke.tasks.TaskList;

public class PrintTaskListCommand extends Command {
    TaskList tasks;

    public PrintTaskListCommand(TaskList tasks) {
        this.tasks = tasks;
    }

    @Override
    public void execute() {
        this.tasks.printTaskList();
    }
}
