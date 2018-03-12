package be.unamur.info.b314.compiler.exception;

import org.antlr.v4.runtime.misc.ParseCancellationException;

public class CompilationException extends ParseCancellationException {
    /**
     * Creates a new Exception of type CompilationException
     */
    public CompilationException() {
        super();
    }

    /**
     * Creates a new Exception of type CompilationException with a message.
     * @param message the cause of the Exception
     */
    public CompilationException(String message) {
        super(message);
    }
}