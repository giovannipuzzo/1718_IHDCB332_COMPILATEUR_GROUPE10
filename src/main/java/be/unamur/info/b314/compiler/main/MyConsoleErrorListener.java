
package be.unamur.info.b314.compiler.main;

import org.antlr.v4.runtime.ConsoleErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.misc.ParseCancellationException;

/**
 *
 * @author Xavier Devroey - xavier.devroey@unamur.be
 */
public class MyConsoleErrorListener extends ConsoleErrorListener {

    private boolean errorReported;
    private static final MyConsoleErrorListener instance = new MyConsoleErrorListener();

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) throws ParseCancellationException {
        errorReported = true;
        super.syntaxError(recognizer, offendingSymbol, line, charPositionInLine, msg, e);
        throw new ParseCancellationException("Parsing error: "+msg);
    }
    
    public boolean errorHasBeenReported(){
        return errorReported;
    }

    public static MyConsoleErrorListener getInstance () {
        return instance;
    }
}
