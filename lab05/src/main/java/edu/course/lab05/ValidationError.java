package edu.course.lab05;

public class ValidationError {
    private final int lineNumber;
    private final String message;

    public ValidationError(int lineNumber, String message) {
        this.lineNumber = lineNumber;
        this.message = message;
    }

    public int getLineNumber() { return lineNumber; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "Строка " + lineNumber + ": " + message;
    }
}