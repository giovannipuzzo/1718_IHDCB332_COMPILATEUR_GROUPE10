package be.unamur.info.b314.compiler.utilities;

import com.google.common.base.Preconditions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.io.PrintWriter;

/**
 *
 * @author Xavier Devroey - xavier.devroey@unamur.be
 */
public class PCodePrinter {
    /**
     * Representation of the three types Int, Adr and Bool
     */
    public enum PCodeTypes {
        Int('i'), Adr('a'), Bool('b');

        private final char representation;

        PCodeTypes(char r) {
            representation = r;
        }

    }

    private final PrintWriter writer;

    public PCodePrinter(File outFile) throws FileNotFoundException {
        writer = new PrintWriter(outFile);
    }

    public PCodePrinter(String fileName) throws FileNotFoundException {
        writer = new PrintWriter(fileName);
    }

    public PCodePrinter(OutputStream out) {
        writer = new PrintWriter(out);
    }

    /**
     * Print a constant value
     * @param type the type of the constant value
     * @param value the value of the constant value
     */
    public void printLoadConstant(PCodeTypes type, int value) {
        writer.printf("ldc %s %d", type.representation, value).println();
    }

    /**
     * Load the value of a stored variable at a given address
     * @param type the expected type for the value
     * @param diff
     * @param offset the position in the memory where the variable is stored
     */
    public void printLoad(PCodeTypes type, int diff, int offset) {
        writer.printf("lod %s %d %d", type.representation, diff, offset).println();
    }

    /**
     * Load the memory emplacement where a value will be stored
     * @param type the type of the storage case
     * @param diff
     * @param offset the position in the memory where the value will be stored.
     */
    public void printLoadAdress(PCodeTypes type, int diff, int offset) {
        writer.printf("lda %s %d %d", type.representation, diff, offset).println();
    }

    /**
     * Load the value at the memory address given by the last address on the stack
     * @param type the type of the target memory case
     */
    public void printIndexedFetch(PCodeTypes type) {
        writer.printf("ind %s", type.representation).println();
    }

    /**
     * Save the value at stack n in the emplacement stack n-1
     * @param type the type of the value stored
     */
    public void printStore(PCodeTypes type) {
        writer.printf("sto %s", type.representation).println();
    }
    
    public void printPop() {
        writer.println("pop");
    }

    /**
     * Mark a new stack for the begin of a new function
     * @param diff
     */
    public void printMarkStack(int diff) {
        writer.printf("mst %d", diff).println();
    }

    public void printCallUserProcedure(int paramCount, String name) {
        writer.printf("cup %d @%s", paramCount, name).println();
    }

    /**
     * Set the size of the stack
     * @param spValue the size value
     */
    public void printSetStackPointer(int spValue) {
        writer.printf("ssp %d", spValue).println();
    }

    /**
     * Leave the function context without keeping the last value on the stack
     */
    public void printReturnFromProcedure() {
        writer.println("retp");
    }

    /**
     * Leave the function context but keeps the last item on the stack as return value
     */
    public void printReturnFromFunction() {
        writer.println("retf");
    }

    /**
     * Quit the program
     */
    public void printStop() {
        writer.println("stp");
    }

    /**
     * Print a P-CODE comment
     * @param comment the comment to be printed
     */
    public void printComments(String comment) {
        writer.printf("; %s", comment).println();
    }

    /**
     * Prints a label for a future jump
     * @param label the name of the label
     */
    public void printDefineLabel(String label) {
        writer.printf("define @%s", label).println();
    }

    /**
     * Jump to the given label
     * @param label the label to jump to
     */
    public void printUnconditionalJump(String label) {
        writer.printf("ujp @%s", label).println();
    }

    /**
     * Jump to the given label if the last value on the stack is boolean false.
     * @param label the label to jump to
     */
    public void printFalseJump(String label) {
        writer.printf("fjp @%s", label).println();
    }

    /**
     * Add the two last values on the stack (remove them) and push the result on the stack
     * @param type the type of the addition
     */
    public void printAdd(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("add %s", type.representation).println();
    }

    /**
     * Subtract the two last values on the stack (remove them) and push the result on the stack
     * @param type the type of the subtraction
     */
    public void printSub(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("sub %s", type.representation).println();
    }
    /**
     * Multiply the two last values on the stack (remove them) and push the result on the stack
     * @param type the type of the multiplication
     */
    public void printMul(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("mul %s", type.representation).println();
    }
    /**
     * Divide the two last values on the stack (remove them) and push the result on the stack
     * @param type the type of the division
     */
    public void printDiv(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("div %s", type.representation).println();
    }
    /**
     * Compute the operation modulo the two last values on the stack (remove them) and push the result on the stack
     * @param type the type of the modulo operation
     */
    public void printMod(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("mod %s", type.representation).println();
    }
    /**
     * Check if the two last values on the stack are equals,(remove them) and push the result on the stack
     * @param type the type of the comparison
     */
    public void printEqualsValues(PCodeTypes type) {
        writer.printf("equ %s", type.representation).println();
    }
    /**
     * Check if the value on the stack -1 is smaller than the value on the top of the stack (remove them) and push the result on the stack
     * @param type the type of the comparison
     */
    public void printLess(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("les %s", type.representation).println();
    }

    /**
     * Check if the value on the stack -1 is bigger than the value on the top of the stack (remove them) and push the result on the stack
     * @param type the type of the comparison
     */
    public void printGreather(PCodeTypes type) {
        Preconditions.checkArgument(type.equals(PCodeTypes.Int) || type.equals(PCodeTypes.Adr));
        writer.printf("grt %s", type.representation).println();
    }

    /**
     * Perform the boolean operation or on the two last elements of the stack, remove them and push the result on the stack.
     */
    public void printOr() {
        writer.println("or b");
    }
    /**
     * Perform the boolean operation and on the two last elements of the stack, remove them and push the result on the stack.
     */
    public void printAnd() {
        writer.println("and b");
    }

    /**
     * Invert the last element (must be boolean) on the stack.
     * true -> false
     * false -> true
     */
    public void printNot() {
        writer.println("not b");
    }

    /**
     * Read a value from command line and push it on the stack
     */
    public void printRead() {
        writer.println("read");
    }

    /**
     * Print the last value on the stack on the standard output
     */
    public void printPrin() {
        writer.println("prin");
    }

    public void printCheck(int p, int q) {
        writer.printf("chk %d %d", p, q).println();
    }

    /**
     * Multiply the last element on the stack (must be type address) by the given value, and push the result on the stack.
     * @param q the value that will multiply the last address on the stack
     */
    public void printIndexedAdressComputation(int q) {
        writer.printf("ixa %d", q).println();
    }

    /**
     * Empty buffers
     */
    public void flush() {
        writer.flush();
    }

    /**
     * Empty buffer and close file handler.
     */
    public void close() {
        writer.flush();
        writer.close();
    }

}
