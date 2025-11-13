package app.exception;

public class DataValidationException extends Exception {
    public DataValidationException(String mensaje) {
        super(mensaje);
    }
}
