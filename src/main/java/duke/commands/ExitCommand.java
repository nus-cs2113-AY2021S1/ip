package duke.commands;

import duke.Ui;


/**
 * The class represents exit command.
 */
public class ExitCommand extends Command{

    /**
     * Executes the exit command.
     * The program will be terminated.
	 * @return
	 */
    @Override
    public int execute() {
        Ui.sayGoodbye();
        System.exit(0);
        return 1; // dummy return
    }
}