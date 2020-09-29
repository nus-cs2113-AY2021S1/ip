package duke.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import duke.Ui;
import duke.exceptions.NoSuchTaskException;
import java.util.Map;
import java.util.HashMap;

/**
 * The class handles the list of Tasks.
 */
public class TaskList {
	protected ArrayList<Task> tasks;
	private int tasksArrayLength;

	public TaskList() {
		this.tasks = new ArrayList<>();
		this.tasksArrayLength = 0;
	}

	public ArrayList<Task> getTasks() {
		return this.tasks;
	}

	/**
	 * @param taskId, integer index of the task to delete, starting from 1.
	 * @throws NoSuchTaskException, when the task with taskId not in the list.
	 * @return deletedTask.
	 */
	public Task DeleteTask(int taskId) throws NoSuchTaskException {
		Task deletedTask;
		try {
			deletedTask = this.tasks.get(taskId - 1);
			this.tasks.remove(taskId - 1);
			this.tasksArrayLength -= 1;
		} catch (IndexOutOfBoundsException e) {
			throw new NoSuchTaskException();
		}
		return deletedTask;
	}

	/**
	 * Prints all elements in this.tasks (an array list).
	 * Return nothing.
	 */
	public void printTaskList() {
		int taskId = 1;

		System.out.println(Ui.SEPARATOR);
		System.out.println("Here are the tasks in your list:");

		for (Task task: this.tasks) {
			if (task==null) {
				break;
			} else {
				System.out.printf("%d.%s\n", taskId, task);
				taskId++;
			}
		}

		System.out.println(Ui.SEPARATOR);
	}

	/**
	 * Sets the task to "done" status.
	 * @param setTaskId the id of task to set
	 */
	public void setTaskDone(Integer setTaskId) {
		try {
			Task targetTask = this.tasks.get(setTaskId);
			targetTask.setDone();

			System.out.println(Ui.SEPARATOR);
			System.out.printf("Nice! I've marked this task as done: \n[%s] %s\n",
					targetTask.getStatusIcon(),targetTask.getDescription());
			System.out.println(Ui.SEPARATOR);
		}
		catch (NullPointerException e) {
			System.out.printf("duke.tasks.Task %d does not exist.\n", setTaskId);
		}
	}

	/**
	 * Appends the task at the end of array list
	 * @param task new task to append
	 */
	public void add(Task task) {
		this.tasks.add(task);
		this.tasksArrayLength += 1;
	}

	public int getTasksArrayLength() {
		return this.tasksArrayLength;
	}

	/**
	 * Finds all tasks with the same specified date
	 * @param date LocalDate
	 * @return results in map form <code>Integer, Task</code>
	 */
	public Map<Integer, Task> findTasksOnDate(LocalDate date) {
		Map<Integer, Task> results = new HashMap<>();
		Task buffer;
		for (int i = 0; i < this.getTasksArrayLength(); i++) {
			buffer = this.tasks.get(i);
			if (buffer.getDatetime() == null) {
				continue;
			} else if (buffer.getDatetime().equals(date)) {
				results.put(i+1, this.tasks.get(i));
			}
		}
		return results;
	}
}
