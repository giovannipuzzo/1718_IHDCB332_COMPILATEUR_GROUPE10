package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Square;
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


    @Override
    public TypeForB314 visitNameOfTrue(B314Parser.NameOfTrueContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfFalse(B314Parser.NameOfFalseContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfEnnemiIsDirection(B314Parser.NameOfEnnemiIsDirectionContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfGraalIsDirection(B314Parser.NameOfGraalIsDirectionContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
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


    @Override
    public TypeForB314 visitExprD(B314Parser.ExprDContext ctx) {

        //CASE FUNCTION
        if(ctx.ID() != null && ctx.LPAREN() != null && ctx.RPAREN() != null){
            LOG.trace("Assumed function: "+ctx.ID());
            return new TypeForB314(scope.getFuncType(ctx.ID().getText()));
        }

        //CASE PARENTHESES
        if(ctx.LPAREN() != null && ctx.RPAREN()!= null && ctx.ID() == null){
            LOG.trace("Descending into parentheses: "+ ctx.exprD(0).getText());
            return visit(ctx.exprD(0));
        }

        //OPERATION
        if(ctx.operation() != null){
           TypeForB314 operType = visit(ctx.operation());
           LOG.trace("Operation: "+ctx.operation().getText());
           TypeForB314 operand = visit(ctx.exprD(0));
            LOG.trace("Assumed types "+operand+" for "+ctx.exprD(0).getText()+" and "+ operType+" for operator "+ctx.operation().getText());
           if(operType.equals(operand)){
               return operType;
           }else{
               throw new CompilationException("Incompatible types! "+operand.toString() +" and "+operType.toString()+" for operation "+ctx.operation().toString());
           }
        }

        //OPERATOR
        if(ctx.operator()!=null){
            TypeForB314 operType = visit(ctx.operator());
            LOG.trace("Operator: "+ctx.operator().getText());
            TypeForB314 operand = visit(ctx.exprD(0));
            LOG.trace("Assumed types "+operand +" for "+ctx.exprD(0).getText()+" and "+operType+" for operator "+ctx.operator().getText());
            if(operType.equals(operand)){
                return operType;
            }else{
                throw new CompilationException("Incompatible types! "+operand.toString() +" and "+operType.toString()+" for operator "+ctx.operator().getText());
            }
        }

        if(ctx.exprEnt()!=null){
            return visit(ctx.exprEnt());
        }

        if(ctx.exprCase()!= null){
            return visit(ctx.exprCase());
        }

        if(ctx.exprBool() != null){
            return visit(ctx.exprBool());
        }

        if(ctx.exprG()!= null){
            return visit(ctx.exprG());
        }

        throw new CompilationException("No compatible type for exprD.");

    }
private TypeForB314 checkType(TypeForB314 type){
    if(type.getForB314()==Integer.class || type.getForB314()==Boolean.class){
        return type;
    }else{
        throw new CompilationException("Incompatible type for comparison: "+type.getForB314());
    }
}

    @Override
    public TypeForB314 visitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx) {
        LOG.trace("Visiting "+ctx.getChild(1).getText());
        if(visit(ctx.exprD()).getForB314()==Boolean.class){
            return new TypeForB314(Boolean.class);
        }else{
            throw new CompilationException("Boolean type only for not expression");
        }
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
    public TypeForB314 visitBool(B314Parser.BoolContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitInt(B314Parser.IntContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfSquare(B314Parser.NameOfSquareContext ctx) {
        return new TypeForB314(Square.class);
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

    @Override
    public TypeForB314 visitNameOfContent(B314Parser.NameOfContentContext ctx) {
        return new TypeForB314(Square.class);
    }

    @Override
    public TypeForB314 visitNameOfExprCase(B314Parser.NameOfExprCaseContext ctx) {
        TypeForB314 i = visit(ctx.exprD(0));
        TypeForB314 j = visit(ctx.exprD(1));
        if(i.getForB314()== Integer.class && j.getForB314()==Integer.class) {
            return new TypeForB314(Square.class);
        }else{
            throw new CompilationException("The indexes of an array have to be integer. Got "+i.getForB314().getName() + " and "+j.getForB314().getName());
        }
    }



    @Override
    public TypeForB314 visitNum(B314Parser.NumContext ctx) {
        if(ctx.MINUS()==null) {
            LOG.trace("Found integer : " + ctx.POSITIVE());
        }else{
            LOG.trace("Found integer : " +ctx.MINUS()+ ctx.POSITIVE());

        }
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfLatitude(B314Parser.NameOfLatitudeContext ctx) {
        LOG.trace("Found latitude.");
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfLongitude(B314Parser.NameOfLongitudeContext ctx) {
        LOG.trace("Found longitude.");
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfGridSize(B314Parser.NameOfGridSizeContext ctx) {
        LOG.trace("Found grid size.");
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfAmmoOrUsableCount(B314Parser.NameOfAmmoOrUsableCountContext ctx) {
        LOG.trace("Found item count.");
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfLife(B314Parser.NameOfLifeContext ctx) {
        LOG.trace("Found life.");
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfID(B314Parser.NameOfIDContext ctx) {
        LOG.trace("Found usage of "+ctx.ID()+" -> will now search it's type.");
        return new TypeForB314(scope.getType(ctx.ID().toString()));
    }

    @Override
    public TypeForB314 visitFctDecl(B314Parser.FctDeclContext ctx) {
        TypeForB314 type;
        if(ctx.scalar()==null){
            if(ctx.VOID()==null){
                throw new CompilationException("No return type for function");
            }else{
                LOG.trace("This function returns nothing");
                type= TypeForB314.NOTHING;
            }
        }else{
            type= visit(ctx.scalar().primitive());
        }
        LOG.trace("Will now declare function "+ctx.ID() +" as "+type);
        scope.declareFunction(ctx.ID().toString(), type.getForB314());
        //TODO verify if return type or nothing here
        return type;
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

    @Override
    public TypeForB314 visitNameOfPlus(B314Parser.NameOfPlusContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfMinus(B314Parser.NameOfMinusContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfMulti(B314Parser.NameOfMultiContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfDivion(B314Parser.NameOfDivionContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfModulo(B314Parser.NameOfModuloContext ctx) {
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfAnd(B314Parser.NameOfAndContext ctx) {
        LOG.trace("visit AND "+ctx.parent.getParent().getChildCount());
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfOr(B314Parser.NameOfOrContext ctx) {
        LOG.trace("visit OR "+ctx.parent.getParent().getChildCount());
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfLessthan(B314Parser.NameOfLessthanContext ctx) {
        LOG.trace("visit LESSTHAN "+ctx.parent.getParent().getChildCount());
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfgreaterthan(B314Parser.NameOfgreaterthanContext ctx) {
        LOG.trace("visit GREATERTHAN "+ctx.parent.getParent().getChildCount());
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfEquals(B314Parser.NameOfEqualsContext ctx) {
        LOG.trace("visit EQUALS "+ctx.parent.getParent().getChildCount());
        return new TypeForB314(Integer.class);
    }
}