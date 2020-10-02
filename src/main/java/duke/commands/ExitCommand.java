package duke.commands;

import duke.Ui;


/**
 * The class represents exit command.
 */
public class ExitCommand extends Command{

    /**
     * Executes the exit command.
     * The program will be terminated.
     */
    @Override
    public void execute() {
        Ui.sayGoodbye();
        System.exit(0);
    }
}