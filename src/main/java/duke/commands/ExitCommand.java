package duke.commands;

import duke.Ui;


public class ExitCommand extends Command{
    @Override
    public void execute() {
        Ui.sayGoodbye();
        System.exit(0);
    }
}