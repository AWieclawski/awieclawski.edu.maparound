package edu.awieclawski.maparound.exceptions;

public class JsonValueException extends IllegalArgumentException {
    public JsonValueException() {
    }

    public JsonValueException(String s) {
        super(s);
    }

    public JsonValueException(String message, Throwable cause) {
        super(message, cause);
    }

    public JsonValueException(Throwable cause) {
        super(cause);
    }
}
