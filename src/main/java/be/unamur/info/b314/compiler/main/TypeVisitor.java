package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.TypeUtilities;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * TypeVisitor working with Type For B314.
 */
public class TypeVisitor extends B314BaseVisitor<TypeForB314> {

    private Global scope;
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public TypeVisitor(Global scope){
        this.scope = scope;
        PrinterUtilities.getInstance().initialize();
    }

    @Override
    public TypeForB314 visitVarDecl(B314Parser.VarDeclContext ctx){
        String varName = ctx.ID().toString();
        ParseTree type = ctx.type().getChild(0);
        Class result;
        if(type.getClass() == B314Parser.ScalarContext.class){
            LOG.trace("Type of scalar.");
            ParseTree scalar = type.getChild(0);
            LOG.trace("Will now register scalar "+varName+" as "+scalar.getClass());
            result = TypeUtilities.getInstance().determineScalarType(scalar);
            scope.putType(varName, result);
        }else{
            LOG.trace("Type of array");
            ParseTree arrayScalar = type.getChild(0);
            LOG.trace(""+type.getChildCount());
            ParseTree arrayType = arrayScalar.getChild(0);
            LOG.trace(""+arrayScalar.getChildCount());
            LOG.trace("Will now register array "+varName+" as "+arrayType.getClass());
            result = TypeUtilities.getInstance().determineScalarType(arrayType);
            //TODO size
            scope.putArray(varName, result, null);
        }
        //scope.putVar(ctx.ID().toString());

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