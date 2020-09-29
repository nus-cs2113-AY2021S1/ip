package duke.commands;

import duke.tasks.TaskList;


/**
 * Represents command to set certain task as "done" status.
 */
public class SetTaskDoneCommand extends Command{
    TaskList tasks;
    int taskIndex;

    /**
     *
     * @param tasks task list
     * @param taskIndex index of element to set (starting from 1)
     */
    public SetTaskDoneCommand(TaskList tasks, int taskIndex) {
        this.tasks = tasks;
        this.taskIndex = taskIndex;
    }

    @Override
    public void execute() {
        this.tasks.setTaskDone(taskIndex-1);
    }
}
