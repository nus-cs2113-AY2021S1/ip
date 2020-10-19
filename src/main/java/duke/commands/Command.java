package duke.commands;

/**
 * Abstract class represents command.
 * <code>this.execute()</code> performs the execution function.
 */
public abstract class Command {
	/**
	 * @return integer, only used for testing-purpose
	 */
	public abstract int execute();
}
