package duke.commands;

import duke.functions.Finder;
import duke.tasks.Task;
import duke.Ui;
import duke.tasks.TaskList;
import java.util.Map;


/**
 * The class represents the command to search tasks with keyword.
 */
public class SearchKeywordCommand extends Command {
	private String keyword;
	private TaskList tasks;

	/**
	 * Constructs SearchKeywordCommand.
	 * @param keyword the keyword in string format to search
	 * @param tasks task list to search
	 */
	public SearchKeywordCommand(String keyword, TaskList tasks) {
		super();
		this.keyword = keyword;
		this.tasks = tasks;
	}

	/**
	 * Prints all results line-by-line. The index matches with the one in original task list of duke.
	 * @return
	 */
	@Override
	public int execute() {
		Finder finder = new Finder(this.tasks);
		Map<Integer, Task> results = finder.find(this.keyword);

		System.out.println(Ui.SEPARATOR);
		System.out.println("Here are the matching tasks in your list:");
		for (Map.Entry<Integer, Task> entry: results.entrySet()) {
			System.out.printf("%d.%s\n", entry.getKey(), entry.getValue());
		}
		System.out.println(Ui.SEPARATOR);

		return 1;
	}
}
