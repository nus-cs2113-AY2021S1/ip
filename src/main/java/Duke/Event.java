package Duke;

public class Event extends Task {

    protected String by;

    public Event(String description, String by) {
        super(description);
        this.by = by;
    }

    @Override
    public String getDescription() {
        return "[E]" + super.getDescription() + " (by: " + by + ")";
    }
}
