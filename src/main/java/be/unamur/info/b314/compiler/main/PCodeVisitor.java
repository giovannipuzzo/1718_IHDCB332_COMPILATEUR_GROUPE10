package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.PCodeStack;
import be.unamur.info.b314.compiler.models.Stack;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.utilities.Properties;
import com.sun.org.apache.xpath.internal.operations.Bool;
import javafx.print.Printer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Objects;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;
    private Global scope;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeVisitor.class);
    private String name;
    private String direction;




     PCodeVisitor(PCodePrinter printer, Global scope)
    {
        Objects.requireNonNull(printer);
        this.scope = scope;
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
        PrinterUtilities.getInstance().beginProgram(printer);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, "Global");
        super.visitWorld(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitStrategy(B314Parser.StrategyContext ctx) {
        LOG.trace(Properties.PCODE+"Strategy declaration");
        PrinterUtilities.getInstance().beginProgram(printer);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, "Global");
        super.visitStrategy(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitFctDecl(B314Parser.FctDeclContext ctx) {
        name = ctx.ID().getText();
        PrinterUtilities.getInstance().printtFunctionHeader(printer, name);
        scope.loadFunctionScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        super.visitFctDecl(ctx);
        scope.unloadFunctionScope(name);
        if(ctx.VOID() == null){
            printer.printReturnFromProcedure();
        }else{
            printer.printReturnFromFunction();
        }
        PrinterUtilities.getInstance().printFunctionFooter(printer, name);
        return TypeForB314.NOTHING;
    }

        @Override
    public Object visitClauseWhen(B314Parser.ClauseWhenContext ctx) {
        name = "when@"+ctx.exprD().getText();
        scope.loadWhenScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        super.visitClauseWhen(ctx);
        scope.unloadWhenScope(name);
        return TypeForB314.NOTHING;
    }


    @Override
    public Object visitNameOfExprG(B314Parser.NameOfExprGContext ctx) {
        String varName = ctx.ID().getSymbol().getText();
        Class<? extends Object> type = scope.getType(varName);
        LOG.trace("PCODE EXPRG for :"+varName+" as "+type);
        if(scope.isArray(varName)){
            ArrayList<Integer> sizes = scope.getSizeOfArray(varName);
            LOG.trace(varName + "is an array of "+sizes.size()+" dimensions.");
            if(sizes.size() == 1 ){
                printer.printLoadAdress(PrinterUtilities.getInstance().matchPCodeType(type),0, scope.getOffset(varName+"_0"));
                visit(ctx.exprD().get(0));
                printer.printIndexedAdressComputation(1);
            }else if(sizes.size() == 2){
                printer.printLoadAdress(PrinterUtilities.getInstance().matchPCodeType(type), 0, scope.getOffset(varName+"_0_0"));
                visit(ctx.exprD().get(0));
                printer.printIndexedAdressComputation(sizes.get(1));
                visit(ctx.exprD().get(1));
                printer.printIndexedAdressComputation(1);
            }else{
                throw new CompilationException("PCODE Invalid size of array");
            }
        }else{
            LOG.trace(varName+"is a not an array.");
            printer.printLoadAdress(PrinterUtilities.getInstance().matchPCodeType(type), 0, scope.getOffset(varName));
            printer.printIndexedAdressComputation(1);
        }
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitClauseDefault(B314Parser.ClauseDefaultContext ctx) {
        LOG.trace(Properties.PCODE+"Default clause");
        name = "when@"+ctx.DEFAULT().getText();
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
        return TypeForB314.NOTHING;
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
        direction = ctx.direction().getText();
       char first = direction.charAt(0); //nswe
        switch (first){
            case 'n':
                printer.printComments("Move North");
                PrinterUtilities.getInstance().endWithReturnCode(printer,1);
                break;
            case 's':
                printer.printComments("Move South");
                PrinterUtilities.getInstance().endWithReturnCode(printer,2);
                break;
            case 'w':
                printer.printComments("Move West");
                PrinterUtilities.getInstance().endWithReturnCode(printer,3);
                break;
            case 'e':
                printer.printComments("Move East");
                PrinterUtilities.getInstance().endWithReturnCode(printer,4);
                break;
            default:
                throw new CompilationException("PCode invalid direction");
        }

        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitNameOfShootDirection(B314Parser.NameOfShootDirectionContext ctx) {
         direction = ctx.direction().getText();
        char first = direction.charAt(0); //nswe
        switch (first){
            case 'n':
                printer.printComments("Shoot North");
                PrinterUtilities.getInstance().endWithReturnCode(printer,5);
                break;
            case 's':
                printer.printComments("Shoot South");
                PrinterUtilities.getInstance().endWithReturnCode(printer,6);
                break;
            case 'w':
                printer.printComments("Shoot West");
                PrinterUtilities.getInstance().endWithReturnCode(printer,7);
                break;
            case 'e':
                printer.printComments("Shoot East");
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
        return super.visitNameOfDoNothing(ctx);
    }

    @Override
    public Object visitInstruction(B314Parser.InstructionContext ctx) {
        if(ctx.NOINSTR()!=null){
            printer.printUnconditionalJump("skip");
        }
        super.visitInstruction(ctx);
        return TypeForB314.NOTHING;
    }


    @Override
    public Object visitExprD(B314Parser.ExprDContext ctx) {

        visitExprDWithStack(ctx, new PCodeStack());
        return TypeForB314.NOTHING;
    }

    private void visitExprDWithStack(B314Parser.ExprDContext ctx, PCodeStack stack) {

        //FIRST WE CHECK THE SIMPLE TYPES

        Object t=null;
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
        if(ctx.ID() != null && ctx.LPAREN() != null && ctx.RPAREN() != null){
            LOG.trace("Assumed function: "+ctx.ID());
            for(B314Parser.ExprDFuncVarContext exprDFuncVarContext : ctx.exprDFuncVar()){
                super.visit(exprDFuncVarContext);
            }
            t =  new TypeForB314(scope.getFuncType(ctx.ID().getText()));
        }
        int idx = 0;

        //CASE PARENTHESES
        if(ctx.LPAREN() != null && ctx.RPAREN()!= null && ctx.ID() == null){
            LOG.trace("Descending into parentheses: "+ ctx.exprD(0).getText());
            visitExprDWithStack(ctx.exprD(0), stack);
            idx++;//offset as the parentheses have already been executed
        }
        if(t!=null) {
            stack.addElement(t);
            LOG.trace("Put " + t + " in stack.");
        }else{
            LOG.trace("No null added. Let's see what we have after.");
        }

        if(ctx.operation()!= null){
            LOG.trace("PCODE put "+ctx.operation().getText());
            stack.addOperator(new Operator(ctx.operation().getText()));
             visitExprDWithStack(ctx.exprD(idx), stack);
        }


        if(ctx.operator()!= null){
            LOG.trace("PCODE put "+ctx.operator().getText());
            stack.addOperator(new Operator(ctx.operator().getText()));
            visitExprDWithStack(ctx.exprD(idx), stack);
        }


        if(ctx.operator()==null && ctx.operation() == null){
            LOG.trace("Last type: "+t);
        }

        /*if(t==null) {
            throw new CompilationException("No compatible type for exprD.");
        }else{
        }*/

        stack.decompose();

    }

    @Override
    public Object visitNameOfTrue(B314Parser.NameOfTrueContext ctx) {
        return new TypeForB314(Boolean.class, 1);
    }

    @Override
    public Object visitNameOfFalse(B314Parser.NameOfFalseContext ctx) {
        return new TypeForB314(Boolean.class, 0);
    }

    @Override
    public Object visitNum(B314Parser.NumContext ctx) {
        try {
            Integer value = Integer.parseInt(ctx.POSITIVE().getText());
            if(ctx.MINUS() != null){
                value = -value;
            }
            LOG.trace("Analyzed PCODE integer as "+value);
            return new TypeForB314(Integer.class, value);
        }catch (NumberFormatException e){
            throw new CompilationException("Invalid format for integer: "+ctx.POSITIVE().getText());
        }
    }


}
