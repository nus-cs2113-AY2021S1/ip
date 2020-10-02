package duke.tasks;

import java.time.LocalDate;


/**
 * The class of task.
 * Some important attributes are description, isDone, datetime, and numTotalTasks (class-level).
 */
public class Task {
    protected String description;
    protected boolean isDone;
    protected static int numTotalTasks = 0;
    protected LocalDate datetime = null;

    protected Task(String description) {
        this.description = description;
        this.isDone = false;
        numTotalTasks++;
    }

    /**
     * Returns the icon that represents the status.
     * @return statusIcon, ✓ if done, ✘ if not done
     */
    public String getStatusIcon() {
        return (isDone ? "\u2713" : "\u2718"); //return tick or X symbols
    }

    /**
     * Sets the object to done status.
     */
    public void setDone() {
        isDone = true;
    }

    /**
     * Returns description.
     * @return this.description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the number of tasks in the Task class.
     * @return Task.numTotalTasks
     */
    public static int getNumTotalTasks() {
        return numTotalTasks;
    }

    /**
     * Returns string-formatted task, e.g. [✓]description.
     * @return formatted string
     */
    @Override
    public String toString(){
        return "[" + this.getStatusIcon() + "]" + this.getDescription();
    }

    /**
     * Parses the task information from the string.
     * @param taskInString string to parse
     * @param tasks TaskList where to append the parsed task
     * @return false if the input syntax is wrong, else true
     */
    public static boolean parseTask(String taskInString, TaskList tasks) {
        char type = taskInString.charAt(1);
        char status = taskInString.charAt(4);
        taskInString = taskInString.substring(6);
        Task buffer;
        String[] splitCommands;
        String description;
        String time;

        switch (type) {
        case 'T':
            buffer = new Todo(taskInString);
            break;
        case 'E':
            splitCommands = taskInString.split("\\(at: ");
            description = splitCommands[0].strip();
            time = splitCommands[1].substring(0, splitCommands[1].length()-1).strip();
            buffer = new Event(description, time);
            break;
        case 'D':
            splitCommands = taskInString.split("\\(by: ");
            description = splitCommands[0].strip();
            time = splitCommands[1].substring(0, splitCommands[1].length()-1).strip();
            buffer = new Deadline(splitCommands[0], splitCommands[1]);
            break;
        default:
            System.out.println("Error: Wrong input file syntax.");
            return false;
        }
        if (status == '\u2713') {
            buffer.setDone();
        }
        tasks.add(buffer);
        return true;
    }

    /**
     * Returns datetime of the task.
     * @return this.datetime
     */
    public LocalDate getDatetime() {
        return datetime;
    }
}