package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TypeVisitor working with Type For B314.
 */
public class TypeVisitor extends B314BaseVisitor<TypeForB314> {
    private Global scope;

    private static final Logger LOG = LoggerFactory.getLogger(B314BaseVisitor.class);
    public TypeVisitor(Global scope){
        this.scope = scope;
        PrinterUtilities.getInstance().initialize();
    }

    @Override
    public TypeForB314 visitVarDecl(B314Parser.VarDeclContext ctx){
        LOG.trace("Will register: "+ctx.ID().toString()+" as "+ctx.type().toString());
        scope.putVar(ctx.ID().toString());
        return TypeForB314.NOTHING;
    }



}