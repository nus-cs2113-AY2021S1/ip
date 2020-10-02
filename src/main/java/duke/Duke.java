package duke;


/**
 * The command-line-based chat-bot called Duke.
 * The storage file path can be specified through command-line argument.
 * The default path is <code>data/duke.txt</code>.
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
