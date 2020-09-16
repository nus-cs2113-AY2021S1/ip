package Duke;

public class Event extends Task {

    protected String by;

    public Event(String description, String by) {
        super(description);
        this.by = by;
    }
    public String getTaskType() {
        return "[E]";
    }

    public String getBy() {
        return by;
    }
    @Override
    public String getDescription() {
        return "[E]" + super.getDescription() + " (by: " + by + ")";
    }
}
