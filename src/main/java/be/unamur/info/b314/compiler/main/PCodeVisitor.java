package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.utilities.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Type;
import java.util.Objects;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;
    private Global scope;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeVisitor.class);


    @Override
    public Object visitExprD(B314Parser.ExprDContext ctx) {
        return super.visitExprD(ctx);
    }

    public PCodeVisitor(PCodePrinter printer, Global scope)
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
        String name = ctx.ID().getText();
        scope.loadFunctionScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        super.visitFctDecl(ctx);
        scope.unloadFunctionScope(name);
        if(ctx.VOID() == null){
            printer.printReturnFromProcedure();
        }else{
            printer.printReturnFromFunction();
        }
        return TypeForB314.NOTHING;
    }

        @Override
    public Object visitClauseWhen(B314Parser.ClauseWhenContext ctx) {
        String name = "when@"+ctx.exprD().getText();
        scope.loadWhenScope(name);
        PrinterUtilities.getInstance().printStackSize(scope.getSymbolTableSize(), printer, name);
        super.visitClauseWhen(ctx);
        scope.unloadWhenScope(name);
        return TypeForB314.NOTHING;
    }






    @Override
    public Object visitClauseDefault(B314Parser.ClauseDefaultContext ctx) {
        LOG.trace(Properties.PCODE+"Default clause");
        String name = "when@"+ctx.DEFAULT().getText();
        scope.loadWhenScope(name);
        if(ctx.instrBloc()!=null){
            this.visit(ctx.instrBloc());
        }
        scope.unloadWhenScope(name);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitInstruction(B314Parser.InstructionContext ctx) {
        if(ctx.NOINSTR()!=null){
            printer.printUnconditionalJump("skip");
        }
        super.visitInstruction(ctx);
        return TypeForB314.NOTHING;
    }
}
