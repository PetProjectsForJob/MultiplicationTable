package exception;

public class InvalidTableSizeException extends RuntimeException {
    
    public InvalidTableSizeException(String message) {
        super(message);
    }
    
    public InvalidTableSizeException(String message, Throwable cause) {
        super(message, cause);
    }
}
