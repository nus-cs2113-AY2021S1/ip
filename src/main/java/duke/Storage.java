package duke;

import duke.tasks.Task;
import duke.tasks.TaskList;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;


/**
 * The class that handles read and write operations of the file that stores task list.
 */
public class Storage {
	FileWriter fileWriter;
	File file;
	TaskList readTaskList;

	/**
	 * Constructs Storage object.
 	 * @param filePath the path of the file. If null, data/duke.txt will be used
	 */
	public Storage(String filePath) {
		if (filePath == null) {
			this.file = new File("data/duke.txt");
		} else {
			this.file = new File(filePath);
		}

		if (this.file.exists()) {
			this.readTaskList = this.ImportFile();
		} else {
			this.file.getParentFile().mkdirs();  // Java cannot mkdirs automatically.
			try {
				this.file.createNewFile();
				this.readTaskList = new TaskList();
			} catch (IOException e) {
				System.out.println("Failure: the new file cannot be created.");
			}
		}
	}


	public TaskList getReadTaskList() {
		return this.readTaskList;
	}

	/**
	 * Imports the task list from the existent file, if any.
	 * @return TaskList read from the file
	 */
	private TaskList ImportFile() {
		String buffer;
		TaskList temporaryTaskList = new TaskList();

		try {
			Scanner scanner = new Scanner(this.file);
			while (scanner.hasNext()) {
				buffer = scanner.nextLine();
				Task.parseTask(buffer, temporaryTaskList);
			}
		} catch (IOException e) {
			System.out.println("Failure: the file cannot be imported.");
		}
		return temporaryTaskList;
	}

	/**
	 * Writes the current Duke task list to the file.
	 * @param tasks TaskList to write to the specified file
	 */
	public void WriteTaskListToFile(TaskList tasks) {
		try {
			this.fileWriter = new FileWriter(this.file, false);
			for (Task task : tasks.getTasks()) {
				this.fileWriter.write(task.toString() + '\n');
			}
			this.fileWriter.close();
		} catch (IOException e) {
			System.out.println("Failure: the file cannot be updated.");
		}
	}
}
