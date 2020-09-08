package duke.tasks;

public class Task {
    protected String description;
    protected boolean isDone;
    protected static int numTotalTasks = 0;

    protected Task(String description) {
        this.description = description;
        this.isDone = false;
        numTotalTasks++;
    }

    public String getStatusIcon() {
        return (isDone ? "\u2713" : "\u2718"); //return tick or X symbols
    }

    public void setDone() {
        isDone = true;
    }

    public String getDescription() {
        return description;
    }

    public static int getNumTotalTasks() {
        return numTotalTasks;
    }

    @Override
    public String toString(){
        return "[" + this.getStatusIcon() + "]" + this.getDescription();
    }
}