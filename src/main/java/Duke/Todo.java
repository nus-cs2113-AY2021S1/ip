package Duke;

public class Todo extends Task {

    protected String by;

    public Todo(String description) {
        super(description);
    }

    public String getTaskType() {
        return "[T]";
    }

    @Override
    public String getDescription() {
        return "[T]" + super.getDescription();
    }
}
