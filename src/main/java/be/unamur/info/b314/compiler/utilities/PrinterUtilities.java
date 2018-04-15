package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.main.PCodeVisitor;

/**
 * prints a set of PCode instructions depending on the context
 */
public class PrinterUtilities {
    private static PrinterUtilities instance = new PrinterUtilities();
    public static PrinterUtilities getInstance () {

        return instance;
    }

    public void initialize () {
        instance = new PrinterUtilities();
    }


    public void beginProgram(PCodePrinter printer){
        printer.printComments("BEGIN PROGRAM");
    }


    public void endProgram(PCodePrinter printer){
        printer.printComments("RETURN ZERO");
        printer.printDefineLabel("skip");
        printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, 0);
        printer.printComments("END PROGRAM");
        printer.printUnconditionalJump("stop");
        printer.printDefineLabel("stop");
        printer.printPrin();
        printer.printStop();
    }


}
