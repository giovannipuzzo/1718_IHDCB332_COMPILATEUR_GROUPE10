package be.unamur.info.b314.compiler.utilities;

/**
 * prints a set of PCode instructions depending on the context
 */
public class PrinterUtilities {
    private static PrinterUtilities instance = new PrinterUtilities();
    private final int size_int = 10;
    private final int size_bool = 10;
    private final int size_pointer = 10;
    public static PrinterUtilities getInstance () {

        return instance;
    }

    public void initialize () {

        instance = new PrinterUtilities();
    }
    public void beginProgram(PCodePrinter printer){
        printer.printComments("BEGIN PROGRAM");
        initializeStack(printer);
    }
    public void endProgram(PCodePrinter printer){
        printer.printComments("END PROGRAM");
        printer.printPrin();
        printer.printStop();
    }

    private void initializeStack(PCodePrinter printer){
        printer.printSetStackPointer(size_bool+size_int+size_pointer);
        for(int i=0;i<size_int;i++){
            //Prepare Integers in Stack
            printer.printLoadAdress(PCodePrinter.PCodeTypes.Int, 0, i);
            printer.printRead();
            printer.printStore(PCodePrinter.PCodeTypes.Int);
        }
    }

}
