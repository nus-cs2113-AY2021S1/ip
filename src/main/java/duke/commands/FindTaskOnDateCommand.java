package duke.commands;

import duke.Ui;
import duke.tasks.TaskList;

import java.time.LocalDate;
import duke.tasks.Task;

import java.time.format.DateTimeFormatter;
import java.util.Map;


/**
 * The class represents command to find the task based on date.
 */
public class FindTaskOnDateCommand extends Command{
	private LocalDate datetime;
	private TaskList tasks;

	/**
	 * Constructs FindTaskOnDateCommand object.
	 * @param datetimeString the date in string format
	 * @param tasks task list to search
	 */
	public FindTaskOnDateCommand(String datetimeString, TaskList tasks) {
		this.datetime = LocalDate.parse(datetimeString);
		this.tasks = tasks;
	}

	/**
	 * Executes the searching. The interested tasks will be printed.
	 */
	@Override
	public void execute() {
		Map<Integer, Task> results = this.tasks.findTasksOnDate(this.datetime);

		System.out.println(Ui.SEPARATOR);
		System.out.printf("Tasks on %s: \n", this.datetime.format(DateTimeFormatter.ofPattern("MMM d yyyy")));
		for (Map.Entry<Integer, Task> entry: results.entrySet()) {
			System.out.printf("%d.%s\n", entry.getKey(), entry.getValue());
		}
		System.out.println(Ui.SEPARATOR);
	}
}
