package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;
    private final String PCODE="PCODE: ";
    private static final Logger LOG = LoggerFactory.getLogger(PCodeVisitor.class);

    public PCodeVisitor(PCodePrinter printer)
    {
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
}
