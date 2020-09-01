public class Task {
    private static int totalTask = 0;
    protected String description;
    protected boolean isDone;

    public Task(String description) {
        this.description = description;
        this.isDone = false;
        totalTask++;
    }

    public static int getTotalTask() {
        return totalTask;
    }

    public String getStatusIcon() {
        return (isDone ? "[\u2713]" : "[\u2718]");
    }

    public String getDescription() {
        return getStatusIcon() + " " + description;
    }

    public void markAsDone() {
        this.isDone = true;
    }
}

