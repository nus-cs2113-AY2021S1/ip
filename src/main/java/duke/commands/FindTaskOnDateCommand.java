package duke.commands;

import duke.Ui;
import duke.tasks.TaskList;

import java.time.LocalDate;
import duke.tasks.Task;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Map;


public class FindTaskOnDateCommand extends Command{
	private LocalDate datetime;
	private TaskList tasks;

	public FindTaskOnDateCommand(String datetimeString, TaskList tasks) {
		this.datetime = LocalDate.parse(datetimeString);
		this.tasks = tasks;
	}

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
