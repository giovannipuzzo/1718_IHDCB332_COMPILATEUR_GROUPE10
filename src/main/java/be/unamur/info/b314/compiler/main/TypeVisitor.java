package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.models.Global;
import be.unamur.info.b314.compiler.models.TypeForB314;
import be.unamur.info.b314.compiler.utilities.TypeUtilities;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Type;
import java.util.ArrayList;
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

    /*@Override
    public TypeForB314 visitNameOfSet(B314Parser.NameOfSetContext ctx) {
        TypeForB314 exprG = this.visit(ctx.exprG());
        TypeForB314 exprD = this.visit(ctx.exprD());
        if(exprG.getForB314() == exprD.getForB314()){
            LOG.trace("Type "+exprD.getForB314().getTypeName()+" is equal to "+exprG.getForB314().getTypeName());
            return  TypeForB314.NOTHING;
        }
        else{
            LOG.trace("Type "+exprD.getForB314().getTypeName()+" is NOT equal to "+exprG.getForB314().getTypeName());
            throw new CompilationException("Incompatible types: "+exprD.getForB314().getTypeName()+" and "+exprG.getForB314().getTypeName());
        }
    }
*/

    @Override
    public TypeForB314 visitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx) {
        LOG.trace("Visiting "+ctx.getChild(1).getText());
        return super.visitNameOfNotExprD(ctx);
    }

    @Override
    public TypeForB314 visitNameOfExprG(B314Parser.NameOfExprGContext ctx) {
        //TODO check if position in table is good
        String varName = ctx.ID().toString();
        Class varType = this.scope.getTypeTable(varName);
        LOG.trace(varName+" found as "+varType.getTypeName());
        return new TypeForB314(varType);
    }

    @Override
    public TypeForB314 visitVarDecl(B314Parser.VarDeclContext ctx){
        String varName = ctx.ID().toString();
        ParseTree type = ctx.type().getChild(0);
        Class result;
        if(type.getClass() == B314Parser.ScalarContext.class){
            LOG.trace("Type of scalar.");
            ParseTree scalar = type.getChild(0);
            result = TypeUtilities.getInstance().determineScalarType(scalar.getText());
            scope.putType(varName, result);
        }else{
            LOG.trace("Type of array");
            ParseTree arrayScalar = type.getChild(0);
            ArrayList<Integer> size = TypeUtilities.getInstance().determineSize(type);
            ParseTree arrayType = arrayScalar.getChild(0);
            result = TypeUtilities.getInstance().determineScalarType(arrayType.getText());
            scope.putArray(varName, result, size);
        }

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