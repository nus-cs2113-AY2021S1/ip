package duke;

import duke.tasks.TaskList;


/** The command-line based chat-bot.
 *  The command-line argument specifies the file path, where the task file is stored. The default path is
 *  data/duke.txt. */
public class Duke {
    private Storage fileHandler;
    private Ui ui;
    private TaskList tasks;

    public Duke(String arg) {
        ui = new Ui();
        TaskList tasks = new TaskList();
        fileHandler = new Storage(arg);
    }

    public void run() {
        ui.printLogo();
        ui.greet();
        ui.echo();
    }

    public static void main(String[] args) {
        Duke app = new Duke(args[-1]);  // e.g. java -jar duke.jar data/duke.txt
        app.run();
    }
}
