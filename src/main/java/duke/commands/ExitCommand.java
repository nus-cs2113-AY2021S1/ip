package duke.commands;

import duke.Ui;


/**
 * The class deals with exit process.
 */
public class ExitCommand extends Command{
    @Override
    public void execute() {
        Ui.sayGoodbye();
        System.exit(0);
    }
}