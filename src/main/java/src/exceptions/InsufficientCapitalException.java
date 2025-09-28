package src.exceptions;

public class InsufficientCapitalException extends RuntimeException {
    public InsufficientCapitalException(String message) {
        super(message);
    }
}
