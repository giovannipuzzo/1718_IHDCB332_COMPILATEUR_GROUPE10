package Utilities;

import java.util.HashMap;
import java.util.Map;
import Utilities.PCodePrinter.PCodeTypes;

/**
 * prints a set of PCode instructions depending on the context
 */
public class PrinterUtilities {
    private static PrinterUtilities instance = new PrinterUtilities();
    private Map<String, Boolean> nextActionLabeled;

    private PrinterUtilities () {
        this.nextActionLabeled = new HashMap<>(20);
    }

    public static PrinterUtilities getInstance () {
        return instance;
    }
    public void initialize () {
        instance = new PrinterUtilities();
    }


    public void printNextAction (String actionName, int actionValue, PCodePrinter printer) {
        if (!this.nextActionLabeled.containsKey(actionName)) {
            this.nextActionLabeled.put(actionName, true);
            printer.printUnconditionalJump("next_" + actionName);
            printer.printDefineLabel("next_" + actionName);
            printer.printLoadConstant(PCodeTypes.Int, actionValue);
            printer.printUnconditionalJump("end_program");
        }
    }

    public void printProgramHeader(PCodePrinter printer) {
        // PCode - File header
        printer.printComments(" //");
        printer.printComments(" //");
        printer.printComments(" // init      - initializes the program");
        printer.printComments(" // dvg       - global variables declaration");
        printer.printComments(" // dfg       - functions declaration");
        printer.printComments(" // cws       - when clauses");
        printer.printComments(" // exit      - exit program");
        printer.printComments(" //");

        // init
        printer.printComments(" //");
        printer.printComments(" // init - start");
        printer.printComments(" //");

        printer.printComments(" //");
        printer.printComments(" // init - end");
        printer.printComments(" //");
    }

    public void printProgramFooter(PCodePrinter printer) {
        printer.printDefineLabel("end_program");
        printer.printPrin();
        printer.printStop();
    }
}
