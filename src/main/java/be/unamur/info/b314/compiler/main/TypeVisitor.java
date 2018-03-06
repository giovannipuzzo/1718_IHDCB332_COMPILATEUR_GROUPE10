package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;

import java.util.Objects;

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

    public Global getScope() {
        return scope;
    }

    public void setScope(Global scope) {
        this.scope = scope;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TypeVisitor)) return false;
        TypeVisitor that = (TypeVisitor) o;
        return Objects.equals(getScope(), that.getScope());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getScope());
    }

}