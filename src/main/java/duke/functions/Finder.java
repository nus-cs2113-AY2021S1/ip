package duke.functions;

import java.util.Map;
import java.util.HashMap;
import duke.tasks.Task;
import duke.tasks.TaskList;


/**
 * The class deals with searching/finding function.
 */
public class Finder {
	private TaskList tasks;

	/**
	 * Constructs new Finder object.
	 * @param tasks task list
	 */
	public Finder(TaskList tasks) {
		this.tasks = tasks;
	}

	/**
	 * searches task list and find all tasks containing the keyword.
	 * @param keyword String, the keyword.
	 * @return results
	 */
	public Map<Integer, Task> find(String keyword) {
		Map<Integer, Task> results = new HashMap<>();
		int index = 1;
		for (Task task: this.tasks.getTasks()) {
			if (task.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
				results.put(index, task);
			}
			index++;
		}

		return results;
	}
}
