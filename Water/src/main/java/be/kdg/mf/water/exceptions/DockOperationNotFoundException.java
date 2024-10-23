package be.kdg.mf.water.exceptions;

public class DockOperationNotFoundException extends RuntimeException {

    public DockOperationNotFoundException(String message) {
        super(message);
    }

    public DockOperationNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public DockOperationNotFoundException(Throwable cause) {
        super(cause);
    }

    public DockOperationNotFoundException() {
        super();
    }
}
