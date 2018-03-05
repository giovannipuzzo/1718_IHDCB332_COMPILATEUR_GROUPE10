package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;

/**
 * TypeVisitor working with Type For B314.
 */
public class TypeVisitor extends B314BaseVisitor<TypeForB314> {
    private Global scope;

    public TypeVisitor(Global scope){
        this.scope = scope;
        PrinterUtilities.getInstance().initialize();
    }

    @Override
    public TypeForB314 visitVarDecl(B314Parser.VarDeclContext ctx){
        scope.putVar(ctx.ID().toString());
        return TypeForB314.NOTHING;
    }

}