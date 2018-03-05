package be.unamur.info.b314.compiler.exception;

import org.antlr.v4.runtime.misc.ParseCancellationException;

public class CompilationException extends ParseCancellationException {
    public CompilationException() {
        super();
    }
    public CompilationException(String message) {
        super(message);
    }
}