package duke;


/** Executes command-line based chat-bot.
 *  The command-line argument specifies the file path, where the task file is stored.
 *  The default path is <code>data/duke.txt</code>.
 */
public class Duke {
    private Ui ui;

    private Duke(String arg) {
        ui = new Ui(arg);
    }

    private void run() {
        ui.printLogo();
        ui.printGreetMessage();
        ui.takeInput();
    }

    public static void main(String[] args) {
        try {
            Duke app = new Duke(args[3]);  // e.g. java -jar duke.jar data/duke.txt
            app.run();
        } catch (ArrayIndexOutOfBoundsException e) {
            Duke app = new Duke("data/duke.txt");
            app.run();
        }
    }
}
