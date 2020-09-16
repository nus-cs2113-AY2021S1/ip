package Duke;

public class Deadline extends Task {

    protected String by;

    public Deadline(String description, String by) {
        super(description);
        this.by = by;
    }
    public String getTaskType() {
        return "[D]";
    }
    public String getBy() {
        return by;
    }

    @Override
    public String getDescription() {
        return "[D]" + super.getDescription() + " (at: " + by + ")";
    }
}
