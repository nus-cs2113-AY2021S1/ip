import java.util.Arrays;

public class Task {
    protected String description;
    protected boolean isDone;

    private static int totalTask = 0;

    public Task(String description) {
        this.description = description;
        this.isDone = false;
        totalTask++;
    }

    public String getStatusIcon() {
        return (isDone ? "[\u2713]" : "[\u2718]");
    }

    public static int getTotalTask() {
        return totalTask;
    }

    public String getDescription() {
        return getStatusIcon() + " " + description;
    }

    public void markAsDone() {
        this.isDone = true;
    }
}

