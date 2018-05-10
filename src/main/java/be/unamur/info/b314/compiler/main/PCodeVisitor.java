package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.PCodeStack;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.Operator;
import org.antlr.v4.runtime.tree.ParseTree;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.utilities.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Objects;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;
    private Global scope;
    private boolean storage;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeVisitor.class);


public PCodePrinter getPrinter(){
    return printer;
}

     PCodeVisitor(PCodePrinter printer, Global scope)
    {
        Objects.requireNonNull(printer);
        this.scope = scope;
        storage=false;
        this.printer = printer;
    }

    @Override
    public Object visitVarDecl(B314Parser.VarDeclContext ctx) {
        String var = ctx.ID().getSymbol().getText();
        PrinterUtilities.getInstance().printVariableDeclaration(var,scope, printer);
            return TypeForB314.NOTHING;
    }

    @Override
    public Object visitWorld(B314Parser.WorldContext ctx) {
        LOG.trace(Properties.PCODE+"World declaration");
        PrinterUtilities.getInstance().beginProgram(printer, scope);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, "Global");
        super.visitWorld(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitStrategy(B314Parser.StrategyContext ctx) {
        LOG.trace(Properties.PCODE+"Strategy declaration");
        PrinterUtilities.getInstance().beginProgram(printer, scope);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, "Global");
        super.visitStrategy(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }
    @Override
    public Object visitFctCall(B314Parser.FctCallContext ctx) {
        printer.printMarkStack(0);
        PrinterUtilities.getInstance().printAllGlobalAddress(printer, scope);
        for(B314Parser.ExprDContext exprDContext : ctx.exprD()){
            visit(exprDContext);
        }
        LOG.trace("Cup detail compute: "+ctx.exprD().size()+" + "+scope.getGlobalSymbolTableSize());
        printer.printCallUserProcedure(ctx.exprD().size()+scope.getGlobalSymbolTableSize()-scope.getGlobalNumberOfArray(), "function_"+ctx.ID().getText());
        return PrinterUtilities.getInstance().matchPCodeType(scope.getFuncType(ctx.ID().getText()));
    }
    @Override
    public Object visitFctDecl(B314Parser.FctDeclContext ctx) {
        String name = ctx.ID().getText();
        PrinterUtilities.getInstance().printtFunctionHeader(printer, name);
        scope.loadFunctionScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize()+5-scope.getPARAMETERS_OFFSET()-scope.getGlobalNumberOfArray(), printer, name); //5 is constant function size
        for(B314Parser.VarFuncDeclContext varFuncDeclContext : ctx.varFuncDecl()){
            visit(varFuncDeclContext);
        }
        for(B314Parser.InstructionContext instructionContext: ctx.instruction()){
            visit(instructionContext);
        }
        if(ctx.exprD() != null){
            printer.printLoadAdress(PrinterUtilities.getInstance().matchPCodeType(scope.getFuncType(name)),0,0);
            visit(ctx.exprD());
            printer.printStore(PrinterUtilities.getInstance().matchPCodeType(scope.getFuncType(name)));
            printer.printReturnFromFunction();
        }else{
            printer.printReturnFromProcedure();
        }
        scope.unloadFunctionScope(name);
        PrinterUtilities.getInstance().printFunctionFooter(printer, name);
        return PrinterUtilities.getInstance().matchPCodeType(scope.getFuncType(name));
    }

    @Override
    public Object visitVarFuncDecl(B314Parser.VarFuncDeclContext ctx) {
        //ctx.varDecl()
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfSet(B314Parser.NameOfSetContext ctx) {
        storage=true;
        Object o = visit(ctx.exprG());
        storage=false;
        visit(ctx.exprD());
        String name = ctx.exprG().getChild(0).getText();
        LOG.trace("PCODE will store in "+name);
            printer.printStore(PrinterUtilities.getInstance().matchPCodeType(scope.getType(name)));
        return o;
    }
    @Override
    public Object visitExprG(B314Parser.ExprGContext ctx) {
        String varName = ctx.ID().getSymbol().getText();
        Class type = scope.getType(varName);
        LOG.trace("PCODE EXPRG for: "+varName+" as "+type+" and storage is "+storage);
        if(scope.isArray(varName)){
            ArrayList<Integer> sizes = scope.getSizeOfArray(varName);
            LOG.trace(varName + " is an array of "+sizes.size()+" dimensions.");
            if(sizes.size() == 1 ){
                PrinterUtilities.getInstance().printLoadExprG(printer,scope, varName+"_0", storage, type, scope.getOffset(varName+"_0"));
                storage=false;
                visit(ctx.exprD().get(0));
                printer.printIndexedAdressComputation(1);
            }else if(sizes.size() == 2){
                PrinterUtilities.getInstance().printLoadExprG(printer,scope,varName, storage, type, scope.getOffset(varName+"_0_0"));
                storage=false;
                visit(ctx.exprD().get(0));
                printer.printIndexedAdressComputation(sizes.get(1));
                visit(ctx.exprD().get(1));
                printer.printIndexedAdressComputation(1);
            }else{
                throw new CompilationException("PCODE Invalid size of array");
            }
        }else{
            LOG.trace(varName+"is a not an array.");
            PrinterUtilities.getInstance().printLoadExprG(printer,scope, varName, storage, type,scope.getOffset(varName));
        }
        return PrinterUtilities.getInstance().matchPCodeType(type);
    }

    @Override
    public Object visitNameOfLatitude(B314Parser.NameOfLatitudeContext ctx) {
        PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 0);
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitNameOfLongitude(B314Parser.NameOfLongitudeContext ctx) {
        PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 1);
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitNameOfGridSize(B314Parser.NameOfGridSizeContext ctx) {
        PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 2);
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitNameOfAmmoOrUsableCount(B314Parser.NameOfAmmoOrUsableCountContext ctx) {
        if(ctx.AMMO()!=null){
            PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 5); //AMMO COUNT
        }else{
            String counter = ctx.usable().getChild(0).getText();
            switch (counter){
                case "map":
                    PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 3);
                    break;
                case "radio":
                    PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 4);
                    break;
                case "fruits":
                    PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 6);
                    break;
                case "soda":
                    PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 7);
                    break;
                default:
                        throw new CompilationException("Invalid counter for "+counter);
            }
        }
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitNameOfLife(B314Parser.NameOfLifeContext ctx) {
        PrinterUtilities.getInstance().printLoadConstant(printer, PCodePrinter.PCodeTypes.Int , 8);
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitClauseWhen(B314Parser.ClauseWhenContext ctx) {
        String name = "when@"+ctx.exprD().getText();
        scope.loadWhenScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        visit(ctx.exprD());
        printer.printNot();
        printer.printFalseJump("when_"+name);
        printer.printUnconditionalJump("end_when_"+name);
        printer.printDefineLabel("when_"+name);
        visit(ctx.instrBloc());
        scope.unloadWhenScope(name);
        printer.printDefineLabel("end_when_"+name);
        return TypeForB314.NOTHING;
    }
    @Override
    public Object visitClauseDefault(B314Parser.ClauseDefaultContext ctx) {
        LOG.trace(Properties.PCODE+"Default clause");
        String name = "when@"+ctx.DEFAULT().getText();
        printer.printComments("START "+name);
        scope.loadWhenScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        if(ctx.instrBloc()!=null){
            this.visit(ctx.instrBloc());
        }
        scope.unloadWhenScope(name);
        printer.printComments("END "+name);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfContent(B314Parser.NameOfContentContext ctx) {
        if(ctx.content()!= null){
            PrinterUtilities.getInstance().beginContent();
            super.visitNameOfContent(ctx);
            PrinterUtilities.getInstance().endContent();

        }
        return PCodePrinter.PCodeTypes.Int;
    }


    @Override
    public Object visitNameOfDirt(B314Parser.NameOfDirtContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(0, printer);
    }

    @Override
    public Object visitNameOfRock(B314Parser.NameOfRockContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(1, printer);
    }

    @Override
    public Object visitNameOfVines(B314Parser.NameOfVinesContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(2, printer);
    }

    @Override
    public Object visitNameOfZombie(B314Parser.NameOfZombieContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(3, printer);
    }

    @Override
    public Object visitNameOfEnnemi(B314Parser.NameOfEnnemiContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(4, printer);
    }

    @Override
    public Object visitNameOfPlayer(B314Parser.NameOfPlayerContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(5, printer);
    }
    @Override
    public Object visitNameOfMap(B314Parser.NameOfMapContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(6, printer);
    }

    @Override
    public Object visitNameOfRadio(B314Parser.NameOfRadioContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(7, printer);
    }

    @Override
    public Object visitNameOfAmmo(B314Parser.NameOfAmmoContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(8, printer);
    }

    @Override
    public Object visitNameOfFruits(B314Parser.NameOfFruitsContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(9, printer);
    }

    @Override
    public Object visitNameOfSoda(B314Parser.NameOfSodaContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(10, printer);
    }

    @Override
    public Object visitNameOfGraal(B314Parser.NameOfGraalContext ctx) {
        return PrinterUtilities.getInstance().printObjectConstant(11, printer);
    }



    @Override
    public Object visitNameOfMoveDirection(B314Parser.NameOfMoveDirectionContext ctx) {
       String direction = ctx.direction().getText();
       char first = direction.charAt(0); //nswe
        switch (first){
            case 'n':
                printer.printComments("Move North");
                PrinterUtilities.getInstance().endWithReturnCode(printer,1);
                break;
            case 'e':
                printer.printComments("Move East");
                PrinterUtilities.getInstance().endWithReturnCode(printer,2);
                break;
            case 's':
                printer.printComments("Move South");
                PrinterUtilities.getInstance().endWithReturnCode(printer,3);
                break;
            case 'w':
                printer.printComments("Move West");
                PrinterUtilities.getInstance().endWithReturnCode(printer,4);
                break;
            default:
                throw new CompilationException("PCode invalid direction");
        }

        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfShootDirection(B314Parser.NameOfShootDirectionContext ctx) {
        String direction = ctx.direction().getText();
        char first = direction.charAt(0); //nswe
        switch (first){
            case 'n':
                printer.printComments("Shoot North");
                PrinterUtilities.getInstance().endWithReturnCode(printer,5);
                break;
            case 'e':
                printer.printComments("Shoot East");
                PrinterUtilities.getInstance().endWithReturnCode(printer,6);
                break;
            case 's':
                printer.printComments("Shoot South");
                PrinterUtilities.getInstance().endWithReturnCode(printer,7);
                break;
            case 'w':
                printer.printComments("Shoot West");
                PrinterUtilities.getInstance().endWithReturnCode(printer,8);
                break;
            default:
                throw new CompilationException("PCode invalid direction");
        }

        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfUseUsable(B314Parser.NameOfUseUsableContext ctx) {
        String usable = ctx.usable().getText();
        char first = usable.charAt(0); //mrfs
        switch (first){
            case 'm':
                printer.printComments("Use Map");
                PrinterUtilities.getInstance().endWithReturnCode(printer,9);
                break;
            case 'r':
                printer.printComments("Use Radio");
                PrinterUtilities.getInstance().endWithReturnCode(printer,10);
                break;
            case 'f':
                printer.printComments("Use Fruits");
                PrinterUtilities.getInstance().endWithReturnCode(printer,11);
                break;
            case 's':
                printer.printComments("Use Soda");
                PrinterUtilities.getInstance().endWithReturnCode(printer,12);
                break;
            default:
                throw new CompilationException("PCode invalid usable");
        }

        return TypeForB314.NOTHING;

    }

    @Override
    public Object visitNameOfDoNothing(B314Parser.NameOfDoNothingContext ctx) {
        printer.printComments("Do nothing");
        PrinterUtilities.getInstance().endWithReturnCode(printer,0);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitInstruction(B314Parser.InstructionContext ctx) {
        LOG.trace("PCODE visit instruction: "+ctx.getText());
        if(ctx.NOINSTR()!=null){
            printer.printUnconditionalJump("skip");
        }else{
            if(ctx.NEXT()!=null){
                visit(ctx.action());
            }else {
                super.visitInstruction(ctx);
            }
        }
        return TypeForB314.NOTHING;
    }


    @Override
    public Object visitExprD(B314Parser.ExprDContext ctx) {

        visitExprDWithStack(ctx, new PCodeStack(this), true);
        return TypeForB314.NOTHING;
    }

    private void visitExprDWithStack(B314Parser.ExprDContext ctx, PCodeStack stack, boolean first) {
        //FIRST WE CHECK THE SIMPLE TYPES

        ParseTree t=null;
        if(ctx.exprEnt()!=null){
            LOG.trace("ExprEnt here "+ctx.exprEnt().getText());
            t =ctx.exprEnt();
        }

        if(ctx.exprCase()!= null){
            LOG.trace("ExprCase here "+ctx.exprCase().getText());
            t =ctx.exprCase();
            LOG.trace("Got type "+t);
        }

        if(ctx.exprBool() != null){
            LOG.trace("ExprBool here "+ctx.exprBool().getText());
            t = ctx.exprBool();
        }

        if(ctx.exprG()!= null){
            LOG.trace("ExprG here "+ctx.exprG().getText());
            t =  ctx.exprG();
        }
        //CASE FUNCTION
        if(ctx.fctCall() != null){
            LOG.trace("Function call here "+ctx.fctCall().ID().getText());
            t=ctx.fctCall();
        }
        int idx = 0;

        //CASE PARENTHESES
        if(ctx.LPAREN() != null && ctx.RPAREN()!= null){
            LOG.trace("Descending into parentheses: "+ ctx.exprD(0).getText());
            visitExprDWithStack(ctx.exprD(0), new PCodeStack(this), true);
            idx++;//offset as the parentheses have already been executed
        }
        if(t!=null) {
            stack.addElement(t);
            LOG.trace("Put " + t.getText() + " in stack.");
        }else{
            LOG.trace("No null added. Let's see what we have after.");
        }

        if(ctx.operation()!= null){
            LOG.trace("PCODE put "+ctx.operation().getText());
            stack.addOperator(new Operator(ctx.operation().getText()));
             visitExprDWithStack(ctx.exprD(idx), stack, false);
        }


        if(ctx.operator()!= null){
            LOG.trace("PCODE put "+ctx.operator().getText());
            stack.addOperator(new Operator(ctx.operator().getText()));
            visitExprDWithStack(ctx.exprD(idx), stack, false);
        }


        if(ctx.operator()==null && ctx.operation() == null && t != null){
            LOG.trace("Last type: "+t.getText());
        }
        if(first) {
            stack.decompose();
        }
    }

    @Override
    public Object visitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx) {
        visit(ctx.exprD());
        printer.printNot();
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfTrue(B314Parser.NameOfTrueContext ctx) {
        printer.printLoadConstant(PCodePrinter.PCodeTypes.Bool, 1);
        return PCodePrinter.PCodeTypes.Bool;
    }

    @Override
    public Object visitNameOfFalse(B314Parser.NameOfFalseContext ctx) {
        printer.printLoadConstant(PCodePrinter.PCodeTypes.Bool, 0);
        return PCodePrinter.PCodeTypes.Bool;
    }

    @Override
    public Object visitNum(B314Parser.NumContext ctx) {
        try {
            Integer value = Integer.parseInt(ctx.POSITIVE().getText());
            if(ctx.MINUS() != null){
                value = -value;
            }
            LOG.trace("Analyzed PCODE integer as "+value);
            printer.printLoadConstant(PCodePrinter.PCodeTypes.Int, value);
            return PCodePrinter.PCodeTypes.Int;
        }catch (NumberFormatException e){
            throw new CompilationException("Invalid format for integer: "+ctx.POSITIVE().getText());
        }
    }





    @Override
    public Object visitIfInstr(B314Parser.IfInstrContext ctx) {
        int jumpID = (int) (Math.random()*10000);
        visit(ctx.exprD()); // EVALUATION OF CONDITION
        printer.printNot();
        printer.printFalseJump("if_"+jumpID); //JUMP IF BOOL ON STACK IS FALSE -> NOT BEFORE
        if(ctx.casualElse()!=null){
            printer.printUnconditionalJump("else_"+jumpID);
        }else{
            printer.printUnconditionalJump("end_if_"+jumpID);
        }
        printer.printDefineLabel("if_"+jumpID);
        for(B314Parser.InstructionContext instructionContext : ctx.instruction()){
            LOG.trace("PCODE IF insert instruction "+instructionContext.getText());
            visit(instructionContext);
        }
        printer.printUnconditionalJump("end_if_"+jumpID);
        if(ctx.casualElse()!=null){
            printer.printDefineLabel("else_"+jumpID);
            visit(ctx.casualElse());
        }
        printer.printDefineLabel("end_if_"+jumpID);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitCasualElse(B314Parser.CasualElseContext ctx) {
        return super.visitCasualElse(ctx);
    }

    @Override
    public Object visitWorldInstruction(B314Parser.WorldInstructionContext ctx) {
        return super.visitWorldInstruction(ctx);
    }

    @Override
    public Object visitWorldElse(B314Parser.WorldElseContext ctx) {
        return super.visitWorldElse(ctx);
    }

    @Override
    public Object visitWhileInstr(B314Parser.WhileInstrContext ctx) {
        int jumpID = (int) (Math.random()*10000);
        printer.printDefineLabel("while_"+jumpID);
        visit(ctx.exprD());
        printer.printNot();
        printer.printFalseJump("while_body_"+jumpID);
        printer.printUnconditionalJump("end_while_"+jumpID);
        printer.printDefineLabel("while_body_"+jumpID);
        for(B314Parser.InstructionContext instructionContext : ctx.instruction()){
            visit(instructionContext);
        }
        printer.printUnconditionalJump("while_"+jumpID);
        printer.printDefineLabel("end_while_"+jumpID);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitIfInstrWorld(B314Parser.IfInstrWorldContext ctx) {
        int jumpID = (int) (Math.random()*10000);
        visit(ctx.exprD()); // EVALUATION OF CONDITION
        printer.printNot();
        printer.printFalseJump("if_"+jumpID); //JUMP IF BOOL ON STACK IS FALSE -> NOT BEFORE
        if(ctx.worldElse()!=null){
            printer.printUnconditionalJump("else_"+jumpID);
        }else{
            printer.printUnconditionalJump("end_if_"+jumpID);
        }
        printer.printDefineLabel("if_"+jumpID);
        for(B314Parser.WorldInstructionContext worldInstructionContext : ctx.worldInstruction()){
            LOG.trace("PCODE IF insert instruction "+worldInstructionContext.getText());
            visit(worldInstructionContext);
        }
        printer.printUnconditionalJump("end_if_"+jumpID);
        if(ctx.worldElse()!=null){
            printer.printDefineLabel("else_"+jumpID);
            visit(ctx.worldElse());
        }
        printer.printDefineLabel("end_if_"+jumpID);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitWhileInstrWorld(B314Parser.WhileInstrWorldContext ctx) {
        int jumpID = (int) (Math.random()*10000);
        printer.printDefineLabel("while_"+jumpID);
        visit(ctx.exprD());
        printer.printNot();
        printer.printFalseJump("while_body_"+jumpID);
        printer.printUnconditionalJump("end_while_"+jumpID);
        printer.printDefineLabel("while_body_"+jumpID);
        for(B314Parser.WorldInstructionContext worldInstructionContext : ctx.worldInstruction()){
            visit(worldInstructionContext);
        }
        printer.printUnconditionalJump("while_"+jumpID);
        printer.printDefineLabel("end_while_"+jumpID);
        return TypeForB314.NOTHING;
    }

    /**
     * Computes the address of the element given by nearby
     * The formula is the following:
     *  address = offset + x*length + y
     *  where offset = 17 (first address of case) and length = 9 (square of 9x9).
     * @param ctx the context for parser
     * @return  an empty TypeForB314 (null)
     */
    @Override
    public Object visitNameOfExprCase(B314Parser.NameOfExprCaseContext ctx) {
        printer.printLoadAdress(PCodePrinter.PCodeTypes.Int, 0, 17); //SET POINTER TO FIRST CASE
        visit(ctx.exprD(0));
        printer.printIndexedAdressComputation(9);
        visit(ctx.exprD(1));
        printer.printIndexedAdressComputation(1);
        printer.printIndexedFetch(PCodePrinter.PCodeTypes.Int);
        return PCodePrinter.PCodeTypes.Int;
    }

    @Override
    public Object visitNameOfEnnemiIsDirection(B314Parser.NameOfEnnemiIsDirectionContext ctx) {
        String direction = ctx.direction().getText();
        switch (direction){
            case "north":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,9);
                break;
            case "east":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,10);
                break;
            case "south":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,11);
                break;
            case "west":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,12);
                break;
            default:
                throw new CompilationException("Invalid direction for ennemi");
        }
        return PCodePrinter.PCodeTypes.Bool;
    }

    @Override
    public Object visitNameOfGraalIsDirection(B314Parser.NameOfGraalIsDirectionContext ctx) {
        String direction = ctx.direction().getText();
        switch (direction){
            case "north":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,13);
                break;
            case "east":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,14);
                break;
            case "south":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,15);
                break;
            case "west":
                PrinterUtilities.getInstance().printConstantDirectionIs(printer,16);
                break;
            default:
                throw new CompilationException("Invalid direction for graal");
        }
        return PCodePrinter.PCodeTypes.Bool;
    }


    @Override
    public Object visitComputeExpr(B314Parser.ComputeExprContext ctx) {
        return visit(ctx.exprD());
    }

    @Override
    public Object visitNameOfCase(B314Parser.NameOfCaseContext ctx) {
        return super.visitNameOfCase(ctx);
    }
}
