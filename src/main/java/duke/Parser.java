package duke;

import duke.commands.AddTaskCommand;
import duke.commands.Command;
import duke.commands.CommandWords;
import duke.commands.DeleteTaskCommand;
import duke.commands.ExitCommand;
import duke.commands.FindTaskOnDateCommand;
import duke.commands.PrintTaskListCommand;
import duke.commands.SearchKeywordCommand;
import duke.commands.SetTaskDoneCommand;
import duke.exceptions.*;
import duke.tasks.Deadline;
import duke.tasks.Event;
import duke.tasks.Task;
import duke.tasks.TaskList;
import duke.tasks.Todo;


/**
 * Object to parse out the command according to userInput.
 */
public class Parser {
    TaskList tasks;

    /**
     * Constructs new Parser object.
     * @param tasks the task list of Duke
     */
    public Parser(TaskList tasks) {
        this.tasks = tasks;
    }

    /**
     * Parses out the command based on userInput.
     * @param userInput the user's input string
     * @return returnCommand the target command
     * @throws UnknownCommandException if the command is undefined
     * @throws EmptyContentForCommandException if the description of the command is empty
     */
    public Command parseCommand(String userInput) throws UnknownCommandException, EmptyContentForCommandException {
        String commandWord = userInput.split(" ")[0].toLowerCase();  // All command words are 1st word.
        String taskId;
        Task newTask;
        String[] commandArguments;
        String commandArgument;  // for single argument
        // dummy initialization below, because Java requires return value to be initialized in this case.

        Command returnCommand = null;
        try {
            switch (commandWord) {
                case CommandWords.TERMINATION_SIGNAL:
                    returnCommand = new ExitCommand();
                    break;
                case CommandWords.LIST_PRINT_COMMAND:
                    returnCommand = new PrintTaskListCommand(this.tasks);
                    break;
                case CommandWords.SET_TASK_DONE_COMMAND:
                    try {
                        taskId = userInput.split(" ")[1];  // e.g. done 5
                    } catch (IndexOutOfBoundsException e) {
                        throw new EmptyArgumentException();
                    }
                    returnCommand = new SetTaskDoneCommand(this.tasks, taskId);
                    break;
                case CommandWords.DELETE_COMMAND:
                    try {
                        taskId = userInput.split(" ")[1];  // e.g. delete 5
                    } catch (IndexOutOfBoundsException e) {
                        throw new EmptyArgumentException();
                    }
                    returnCommand = new DeleteTaskCommand(this.tasks, taskId);
                    break;
                case CommandWords.ADD_TODO_COMMAND:
                    newTask = new Todo(userInput.substring(5));  // e.g. todo do homework
                    returnCommand = new AddTaskCommand(newTask, this.tasks);
                    break;
                case CommandWords.ADD_DEADLINE_COMMAND:
                    commandArguments = userInput.substring(9).split("/by");   // e.g. deadline do assignment /by tmr
                    if (commandArguments.length != 2) {
                        Ui.printMissingTimeErrorMessage();
                        return null;
                    }
                    newTask = new Deadline(commandArguments[0].strip(), commandArguments[1].strip());
                    returnCommand = new AddTaskCommand(newTask, this.tasks);
                    break;
                case CommandWords.ADD_EVENT_COMMAND:
                    commandArguments = userInput.substring(6).split("/at");   // e.g. event do assignment /at tmr
                    if (commandArguments.length != 2) {
                        Ui.printMissingTimeErrorMessage();
                        return null;
                    }
                    newTask = new Event(commandArguments[0].strip(), commandArguments[1].strip());
                    returnCommand = new AddTaskCommand(newTask, this.tasks);
                    break;
                case CommandWords.SEARCH_COMMAND:
                    commandArgument = userInput.substring(5);  // e.g. find homework
                    returnCommand = new SearchKeywordCommand(commandArgument, this.tasks);
                    break;
                case CommandWords.SEARCH_TASK_ON_DATE_COMMAND:  // e.g. date 2020-10-03
                    commandArgument = userInput.substring(5);
                    returnCommand = new FindTaskOnDateCommand(commandArgument, this.tasks);
                    break;
                default:
                    throw new UnknownCommandException();
            }
        } catch (StringIndexOutOfBoundsException | EmptyContentForCommandException e) {
            throw new EmptyContentForCommandException();
        } catch (IndexOutOfBoundsException e) {
            System.out.println(Ui.SEPARATOR);
            System.out.println("Please give the correct index.");
            System.out.println(Ui.SEPARATOR);
        } catch (InvalidIndexException e) {
            Ui.printInvalidIndexMessage();
        } catch (EmptyArgumentException e) {
            Ui.printEmptyArgumentMessage();
        } catch (InvalidDatetimeException e) {
            Ui.printInvalidDatetimeMessage();
        }
        return returnCommand;
    }
}
