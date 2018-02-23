package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import Utilities.PCodePrinter;
import Utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314Parser;
import models.BType;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;

    public PCodeVisitor(PCodePrinter printer)
    {
        this.printer = printer;
    }

    @Override
    public BType visitWorld(B314Parser.WorldContext ctx) {

        PrinterUtilities.getInstance().printProgramHeader (this.printer);

        this.visit(ctx.b314World());

        PrinterUtilities.getInstance().printNextAction("do_nothing", 0, this.printer);
        PrinterUtilities.getInstance().printProgramFooter (this.printer);

        return BType.VOID;
    }

}
