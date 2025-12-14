package atlg4.g52275.exception;

/**
 * Exception created for the repository pattern and is thrown when an resources can't be access
 *
 * @author 52275
 */
public class RepositoryException extends Exception{

    /**
     * Create a new instance of RepositoryException without detail message
     */
    public RepositoryException() {
        super();
    }

    /**
     * Create a new instance of RepositoryException with the specified message
     *
     * @param message message of the exception
     */
    public RepositoryException(String message) {
        super(message);
    }

    /**
     * Create a new instance of RepositoryException with the source exception
     *
     * @param exception the source exception
     */
    public RepositoryException(Exception exception){
        super(exception);
    }
}
