package Duke;

public class Task {
    private static int totalTask = 0;
    protected String description;
    protected boolean isDone;

    public Task(String description) {
        this.description = description;
        this.isDone = false;
        totalTask++;
    }
    public String getTaskType() {
        return "[ ]";
    }

    public static int getTotalTask() {
        return totalTask;
    }

    public String getStatusIcon() {
        return (isDone ? "[✓]" : "[✘]");
    }
    public boolean GetisDone() {
        return (isDone);
    }

    public String getBy() {
        return "";
    }


    public String getDescription() {
        return getStatusIcon() + " " + description;
    }

    public void markAsDone() {
        this.isDone = true;
    }
}

