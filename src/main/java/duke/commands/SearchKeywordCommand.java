package duke.commands;

import duke.functions.Finder;
import duke.tasks.Task;
import duke.Ui;
import duke.tasks.TaskList;
import java.util.Map;


public class SearchKeywordCommand extends Command {
	private String keyword;
	private TaskList tasks;

	public SearchKeywordCommand(String keyword, TaskList tasks) {
		super();
		this.keyword = keyword;
		this.tasks = tasks;
	}

	@Override
	public void execute() {
		Finder finder = new Finder(this.tasks);
		Map<Integer, Task> results = finder.find(this.keyword);

		System.out.println(Ui.SEPARATOR);
		System.out.println("Here are the matching tasks in your list:");
		for (Map.Entry<Integer, Task> entry: results.entrySet()) {
			System.out.printf("%d.%s\n", entry.getKey(), entry.getValue());
		}
		System.out.println(Ui.SEPARATOR);
	}
}
