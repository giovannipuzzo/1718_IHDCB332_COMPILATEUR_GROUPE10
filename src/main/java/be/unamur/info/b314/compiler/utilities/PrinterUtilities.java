package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.Pushable;
import be.unamur.info.b314.compiler.models.Square;
import be.unamur.info.b314.compiler.models.TypeForB314;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * prints a set of PCode instructions depending on the context
 */
public class PrinterUtilities {
    private static boolean content = false;
    private final int PARAMETERS = 99;
    private static PrinterUtilities instance = new PrinterUtilities();
    private static final Logger LOG = LoggerFactory.getLogger(PrinterUtilities.class);
    public static PrinterUtilities getInstance () {

        return instance;
    }

    public void initialize () {
        instance = new PrinterUtilities();
    }

/*
1. latitude
2. longitude
3. grid size
4. map count
5. radio count
6. ammo count
7. fruits count
8. soda count
9. life
10. ennemi is north (valeur 0 pour faux et 1 pour vrai)
11. ennemi is east (valeur 0 pour faux et 1 pour vrai)
12. ennemi is south (valeur 0 pour faux et 1 pour vrai)
13. ennemi is west (valeur 0 pour faux et 1 pour vrai)
14. graal is north (valeur 0 pour faux et 1 pour vrai)
15. graal is east (valeur 0 pour faux et 1 pour vrai)
16. graal is south (valeur 0 pour faux et 1 pour vrai)
17. graal is west (valeur 0 pour faux et 1 pour vrai)
18. nearby[0 , 0 ] (la valeur correspond au type de case, comme spécifié à la Section 5.3.2)
19. nearby[0 , 1 ] (la valeur correspond au type de case, comme spécifié à la Section 5.3.2)
20. nearby[0 , 2 ] (la valeur correspond au type de case, comme spécifié à la Section 5.3.2)
...
99 nearby[8 , 8 ] (la valeur correspond au type de case, comme spécifié à la Section 5.3.2)

 */
    public void beginProgram(PCodePrinter printer){
        printer.printComments("BEGIN PROGRAM");
        printer.printComments("Initialization");
        printer.printSetStackPointer(PARAMETERS);
        for(int i=0;i<PARAMETERS;i++){
            if(i < 9){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Int, 0, i);
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, 0);
                printer.printStore(PCodePrinter.PCodeTypes.Int);
            }
            if(i > 8 && i < 17){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Bool, 0, i);
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Bool, 0);
                printer.printStore(PCodePrinter.PCodeTypes.Bool);
            }
            if(i>16){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Adr, 0, i);
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Adr, 0);
                printer.printStore(PCodePrinter.PCodeTypes.Adr);
            }
        }
    }

    /**
     * Returns from program and print the value desired
     * @param rc the constant of the next move
     */
    public void endWithReturnCode(PCodePrinter printer, int rc){
        printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, rc);
        printer.printUnconditionalJump("stop");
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

    public PCodePrinter.PCodeTypes matchPCodeType(Class c){
        if(c.equals(Boolean.class)){
            return PCodePrinter.PCodeTypes.Bool;
        }else if(c.equals(Square.class)){
            return PCodePrinter.PCodeTypes.Adr;
        }else if(c.equals(Integer.class)){
            return PCodePrinter.PCodeTypes.Int;
        }else{
            throw new CompilationException("PCODE Unknown type: "+c);
        }
    }

    public PCodePrinter.PCodeTypes matchPCodeType(Pushable p){
        if(p instanceof TypeForB314){
            return matchPCodeType(((TypeForB314) p).getClass());
        }else{
            throw new CompilationException("Impossible to get matching PCODE type for "+p.toString());
        }
    }


    public void printStackSize(int symbolTableSize, PCodePrinter printer, String name) {
        printer.printComments("Initial size of "+PARAMETERS);
        printer.printComments("Scopes of "+name+" -> size "+symbolTableSize);
        printer.printSetStackPointer(PARAMETERS+symbolTableSize);
    }

    private void printSingleVariable (PCodePrinter printer, PCodePrinter.PCodeTypes type, int pos) {
        printer.printLoadAdress(type, 0, pos+PARAMETERS);
        printer.printLoadConstant(type, 0);
        printer.printStore(type);
    }

    /**
     * Generates the pcode for a variable name known in scope.
     * @param var The variable name
     * @param scope The global scope where the variable is defined
     * @param printer The printer where the pcode will be written.
     */
    public void printVariableDeclaration(String var, Global scope, PCodePrinter printer) {
        LOG.trace("PCODE now processing "+var);
        Class varType = scope.getType(var);
        if(varType.equals(Integer.class)){
            printVariableDeclarationPcode(var, scope, printer, PCodePrinter.PCodeTypes.Int);
        }
        if(varType.equals(Boolean.class)){
            printVariableDeclarationPcode(var, scope, printer, PCodePrinter.PCodeTypes.Bool);
        }
        if(varType.equals(Square.class)){
            printVariableDeclarationPcode(var, scope, printer, PCodePrinter.PCodeTypes.Adr);
        }
    }

    private void printVariableDeclarationPcode(String var, Global scope, PCodePrinter printer, PCodePrinter.PCodeTypes type) {
        LOG.trace("PCODE is integer");
        if(scope.isArray(var)){
            ArrayList<Integer> size = scope.getSizeOfArray(var);
            if(size.size()==1){
                for(int i=0;i<size.get(0);i++){
                    printSingleVariable(printer, type, scope.getOffset(var+"_"+i));
                }
            }else if(size.size() == 2){
                for(int i=0;i<size.get(0);i++){
                    for(int j=0;j<size.get(1);j++){
                        printSingleVariable(printer, type, scope.getOffset(var+"_"+i+"_"+j));
                    }
                }
            }else{
                throw new CompilationException("PCODE bad size for array.");
            }
        }else{
            this.printSingleVariable(printer, type, scope.getOffset(var));
        }
    }

    public Object printObjectConstant(int constant, PCodePrinter printer) {
        if(content) {
            printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, constant);
        }
        return new TypeForB314(Square.class, constant);
    }

    public void beginContent() {
        content = true;
    }
    public void endContent(){
        content = false;
    }

    public void printtFunctionHeader(PCodePrinter printer, String name) {
        printer.printUnconditionalJump("after"+name);
        printer.printComments("START Function "+name);
        printer.printDefineLabel(name);
    }

    public void printFunctionFooter(PCodePrinter printer, String name) {
        printer.printComments("END Function "+name);
        printer.printDefineLabel("after"+name);
    }

    public void printLoadExprG(PCodePrinter printer, PCodePrinter.PCodeTypes pCodeTypes, int offset, boolean storage) {
        if(storage){
            printer.printLoadAdress(pCodeTypes, 0, offset+PARAMETERS);
        }else{
            printer.printLoad(pCodeTypes, 0, offset+PARAMETERS);

        }
    }

    public void printLoadConstant(PCodePrinter printer, PCodePrinter.PCodeTypes pCodeTypes, int offset){
        printer.printLoad(pCodeTypes, 0, offset);
    }
}
