package be.kdg.mf.water.exceptions;

public class BunkerOperationNotFoundException extends RuntimeException {

    public BunkerOperationNotFoundException(String message) {
        super(message);
    }

    public BunkerOperationNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
