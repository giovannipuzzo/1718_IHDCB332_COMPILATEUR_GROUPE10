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


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;
    private final String PCODE= Properties.PCODE;
    private Global scope;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeVisitor.class);
    public PCodeVisitor( PCodePrinter printer, Global scope)
    {
        this.scope = scope;
        this.printer = printer;
    }

    @Override
    public Object visitWorld(B314Parser.WorldContext ctx) {
        LOG.trace(PCODE+"World declaration");
        PrinterUtilities.getInstance().beginProgram(printer);
         super.visitWorld(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitStrategy(B314Parser.StrategyContext ctx) {
        LOG.trace(PCODE+"Strategy declaration");
        PrinterUtilities.getInstance().beginProgram(printer);
        super.visitStrategy(ctx);
        PrinterUtilities.getInstance().endProgram(printer);
        return TypeForB314.NOTHING;
    }


    @Override
    public Object visitClauseDefault(B314Parser.ClauseDefaultContext ctx) {
        LOG.trace(PCODE+"Default clause");
        if(ctx.instrBloc()!=null){
            this.visit(ctx.instrBloc());
        }
        return TypeForB314.NOTHING;
    }

    @Override
    public Object visitInstruction(B314Parser.InstructionContext ctx) {
        if(ctx.NOINSTR()!=null){
            printer.printUnconditionalJump("stop");
        }
        return TypeForB314.NOTHING;
    }
}
