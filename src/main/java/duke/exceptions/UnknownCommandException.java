package duke.exceptions;


/**
 * The exception that is thrown when user gives undefined command keyword.
 * e.g. <code>to-do homework</code> (wrong, it should be <code>todo homework</code>)
 */
public class UnknownCommandException extends Exception{
}
