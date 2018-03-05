package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;


public class PCodeVisitor extends B314BaseVisitor<Object>{

    private final PCodePrinter printer;

    public PCodeVisitor(PCodePrinter printer)
    {
        this.printer = printer;
    }



}
