package be.unamur.info.b314.compiler.utilities;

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

}
