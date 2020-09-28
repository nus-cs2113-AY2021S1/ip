package Duke;

import java.util.Scanner;
import java.util.ArrayList;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Duke {

    private Storage storage;
    private TaskList tasks;
    private Ui ui;

    public Duke(String filePath) throws IOException {
        ui = new Ui();
        storage = new Storage(filePath);
        tasks = new TaskList(storage.load());

    }

    public void run() {
        ui.intro();
        Scanner sc = new Scanner(System.in);
        boolean cont;
        while (sc.hasNextLine()) {
            String line;
            line = sc.nextLine();
            cont = ui.set_tasks(line,this.tasks);
            if (!cont) {
                break;
            }
        }

        ui.outro();

        storage.save(this.tasks.get_tasks());

    }

    public static void main(String[] args) throws IOException {
        new Duke("data/tasks.txt").run();
    }
}