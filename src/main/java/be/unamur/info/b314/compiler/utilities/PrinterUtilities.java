package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.Scope;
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
    public void beginProgram(PCodePrinter printer, Scope scope){
        printer.printComments("BEGIN PROGRAM");
        printer.printComments("Initialization");
        printer.printSetStackPointer(scope.getPARAMETERS_OFFSET());
        for(int i=0;i<scope.getPARAMETERS_OFFSET();i++){
            if(i < 9){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Int, 0, i);
                //printer.printRead();
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, 7);
                printer.printStore(PCodePrinter.PCodeTypes.Int);
            }
            if(i > 8 && i < 17){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Bool, 0, i);
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Bool, 0);
                printer.printStore(PCodePrinter.PCodeTypes.Bool);
            }
            if(i>16){
                printer.printLoadAdress(PCodePrinter.PCodeTypes.Int, 0, i);
                printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, 0);
                printer.printStore(PCodePrinter.PCodeTypes.Int);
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
            return PCodePrinter.PCodeTypes.Int;
        }else if(c.equals(Integer.class)){
            return PCodePrinter.PCodeTypes.Int;
        }else if(c.equals(Void.class)){
            return null;
        }else{
            throw new CompilationException("PCODE Unknown type: "+c);
        }
    }


    public void printStackSize(int symbolTableSize, PCodePrinter printer, String name) {
        printer.printComments("Scopes of "+name+" -> size "+symbolTableSize);
        printer.printSetStackPointer(symbolTableSize);
    }

    private void printSingleVariable (PCodePrinter printer, PCodePrinter.PCodeTypes type, int pos) {
        printer.printLoadAdress(type, 0, pos);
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
        printVariableDeclarationPcode(var, scope, printer, matchPCodeType(varType));
    }

    private void printVariableDeclarationPcode(String var, Global scope, PCodePrinter printer, PCodePrinter.PCodeTypes type) {
        LOG.trace("PCODE is "+type);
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
        return PCodePrinter.PCodeTypes.Int;
    }

    public void beginContent() {
        content = true;
    }
    public void endContent(){
        content = false;
    }

    public void printtFunctionHeader(PCodePrinter printer, String name) {
        printer.printUnconditionalJump("end_function_"+name);
        printer.printComments("START Function "+name);
        printer.printDefineLabel("function_"+name);
    }

    public void printFunctionFooter(PCodePrinter printer, String name) {
        printer.printComments("END Function "+name);
        printer.printDefineLabel("end_function_"+name);
    }

    public void printLoadExprG(PCodePrinter printer, Global scope, String name, boolean storage, Class type, int offset) {
        LOG.trace("PC: Will print exprG");
        if(scope.isInFunction() && scope.isGlobal(name)){
            if(storage) {
                LOG.trace("PC: Storage in function of global variable");
                printer.printLoad(PCodePrinter.PCodeTypes.Adr, 0, offset-scope.getGlobalNumberOfArray());
            }else{
                LOG.trace("PC: Access in function of global variable");
                printer.printLoad(PCodePrinter.PCodeTypes.Adr, 0, offset-scope.getGlobalNumberOfArray());
                printer.printIndexedFetch(matchPCodeType(type));
            }
        }else {
            if(storage){
                LOG.trace("PC: Storage of global variable");
                printer.printLoadAdress(matchPCodeType(type), 0, offset);
            }else{
                LOG.trace("PC: Access of global variable");
                printer.printLoad(matchPCodeType(type), 0, offset);

            }
        }
    }

    public void printLoadConstant(PCodePrinter printer, PCodePrinter.PCodeTypes pCodeTypes, int offset){
        printer.printLoad(pCodeTypes, 0, offset);
    }

    public void printConstantDirectionIs(PCodePrinter printer, int i) {
        printer.printLoad(PCodePrinter.PCodeTypes.Bool,0, i);
    }

    public void printAllGlobalAddress(PCodePrinter printer, Global scope) {
        printer.printComments("Now printing global addresses in case of future usage in function");
        for (String s : scope.getGlobals().keySet()) {
            //if (!scope.isFunction(s)) {
                Class type = scope.getGlobals().get(s);
                if (scope.isGlobalArray(s)) {
                    ArrayList<Integer> sizes = scope.getSizeOfArray(s);
                    if (sizes.size() == 1) {
                        for (int i = 0; i < sizes.get(0); i++) {
                            printer.printComments(s + "_" + i);
                            printer.printLoadAdress(matchPCodeType(type), 0, scope.getGlobalOffsets().get(s + "_" + i) + scope.getPARAMETERS_OFFSET());
                        }
                    } else if (sizes.size() == 2) {

                        for (int i = 0; i < sizes.get(0); i++) {
                            for (int j = 0; j < sizes.get(1); j++) {
                                printer.printComments(s + "_" + i + "_" + j);
                                printer.printLoadAdress(matchPCodeType(type), 0, scope.getGlobalOffsets().get(s + "_" + i + "_" + j) + scope.getPARAMETERS_OFFSET());
                            }
                        }
                    }
                } else {
                    printer.printComments(s);
                    printer.printLoadAdress(matchPCodeType(type), 0, scope.getGlobalOffsets().get(s) + scope.getPARAMETERS_OFFSET());
                }
           // }else {
           //     LOG.trace("Skipped function "+s);
           // }
        }
    }
}
