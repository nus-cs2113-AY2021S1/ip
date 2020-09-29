package duke.commands;

import duke.tasks.TaskList;

public class SetTaskDoneCommand extends Command{
    TaskList tasks;
    int taskIndex;

    public SetTaskDoneCommand(TaskList tasks, int taskIndex) {
        this.tasks = tasks;
        this.taskIndex = taskIndex;
    }

    @Override
    public void execute() {
        this.tasks.setTaskDone(taskIndex-1);
    }
}
