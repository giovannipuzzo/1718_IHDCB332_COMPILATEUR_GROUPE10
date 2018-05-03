package be.unamur.info.b314.compiler.main;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.*;
import be.unamur.info.b314.compiler.models.Stack;
import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import be.unamur.info.b314.compiler.B314BaseVisitor;
import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.utilities.TypeUtilities;
import com.google.common.collect.Lists;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

/**
 * TypeVisitor working with Type For B314.
 */
public class TypeVisitor extends B314BaseVisitor<TypeForB314> {
    private Global scope;
    private static final Logger LOG = LoggerFactory.getLogger(TypeVisitor.class);
    private boolean importOnce;

   public  TypeVisitor(Global scope){
        this.scope = scope;
        PrinterUtilities.getInstance().initialize();
        this.importOnce = false;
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
        TypeForB314 exprD = visitExprDWithStack(ctx.exprD(), new Stack());
        LOG.trace("End of visit.");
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
        return visitExprDWithStack(ctx, new Stack());
    }

    /**
     * Implementation of visit exprD with stack
     * @param ctx the context from the source
     * @param stack the stack from previous parsing
     * @return the result of the analyze
     */
    private TypeForB314 visitExprDWithStack(B314Parser.ExprDContext ctx, Stack stack) {

        //FIRST WE CHECK THE SIMPLE TYPES

        TypeForB314 t=null;
        if(ctx.exprEnt()!=null){
            LOG.trace("ExprEnt here "+ctx.exprEnt().getText());
             t = visit(ctx.exprEnt());
        }

        if(ctx.exprCase()!= null){
            LOG.trace("ExprCase here "+ctx.exprCase().getText());
             t =  visit(ctx.exprCase());
             LOG.trace("Got type "+t);
        }

        if(ctx.exprBool() != null){
            LOG.trace("ExprBool here "+ctx.exprBool().getText());
                t = visit(ctx.exprBool());
        }

        if(ctx.exprG()!= null){
            LOG.trace("ExprG here "+ctx.exprG().getText());
             t =  visit(ctx.exprG());
        }
        //CASE FUNCTION
        if(ctx.ID() != null && ctx.LPAREN() != null && ctx.RPAREN() != null){
            LOG.trace("Assumed function: "+ctx.ID());
             t =  new TypeForB314(scope.getFuncType(ctx.ID().getText()));
            //scope.dictionnaryOfParameters(ctx.ID().toString(),ctx.exprDFuncVar().size());
        }
        int idx = 0;

        //CASE PARENTHESES
        if(ctx.LPAREN() != null && ctx.RPAREN()!= null && ctx.ID() == null){
            LOG.trace("Descending into parentheses: "+ ctx.exprD(0).getText());
            t =visitExprDWithStack(ctx.exprD(0), new Stack());
            idx++;//offset as the parentheses have already been executed
        }
        stack.addType(t);
        LOG.trace("Put "+t+" in stack.");

        if(ctx.operation()!= null){
            LOG.trace("put "+ctx.operation().getText());
            stack.addOperator(new Operator(ctx.operation().getText()));
            TypeForB314 type = visitExprDWithStack(ctx.exprD(idx), stack);
            LOG.trace("Resolved after operator "+type);
        }


        if(ctx.operator()!= null){
            LOG.trace("put "+ctx.operator().getText());
            stack.addOperator(new Operator(ctx.operator().getText()));
            TypeForB314 type = visitExprDWithStack(ctx.exprD(idx), stack);
            LOG.trace("Resolved after operator "+type);
        }


        if(ctx.operator()==null && ctx.operation() == null){
            LOG.trace("Last type: "+t);
        }

        if(ctx.primitive()!= null) {
            LOG.trace("primitive here "+ctx.primitive().getText());
            t = visit(ctx.primitive());
           stack = new Stack();
        }

        if(t==null) {
            throw new CompilationException("No compatible type for exprD.");
        }else{
            return stack.decompose();
        }


    }

    @Override
    public TypeForB314 visitNameOfNotExprD(B314Parser.NameOfNotExprDContext ctx) {
        LOG.trace("Visiting "+ctx.getChild(1).getText());
       // stack.add(new Operator("not")); not can be ignored, as it remains bool
        TypeForB314 type = visitExprDWithStack(ctx.exprD(), new Stack());
        if(type.isBoolean()){
            return new TypeForB314(Boolean.class);
        }else{
            throw new CompilationException("Boolean type only for <<not>> expression (got "+type+")");
        }
    }

    @Override
    public TypeForB314 visitNameOfExprG(B314Parser.NameOfExprGContext ctx) {
        //TODO check if position in table is good
        String varName = ctx.ID().toString();
        Class varType = this.scope.getType(varName);
        LOG.trace(varName+" found as "+varType.getTypeName());
        if(scope.isArray(varName)){
            ArrayList<Integer>  size = scope.getSizeOfArray(varName);
            LOG.trace("Analyzing array sizes of dimensions");
            if(ctx.exprD().size() != size.size()){
                throw new CompilationException("Bad dimension of array "+varName+" (expected "+size.size()+" got "+ctx.exprD().size()+")");
            }
            for(int i=0;i<size.size();i++){
                LOG.trace("Analyzing ARRAY types as indexes.");
                TypeForB314 type = visit(ctx.exprD(i));
                if(!type.isInteger()){
                    throw new CompilationException("Wrong type in array index! Expected Integer, got "+type);
                }
            }
        }
        return new TypeForB314(varType);
    }

    @Override
    public TypeForB314 visitBool(B314Parser.BoolContext ctx) {
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfCase(B314Parser.NameOfCaseContext ctx) {
        LOG.trace("RCASE "+ctx.rcase().getText());
        return new TypeForB314(Square.class);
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
    public TypeForB314 visitArray(B314Parser.ArrayContext ctx) {
        LOG.trace("Array");
        return super.visitArray(ctx);
    }

    @Override
    public TypeForB314 visitDeclareArena(B314Parser.DeclareArenaContext ctx) {
        for (TerminalNode tn:  ctx.POSITIVE() ) {
            if(Integer.parseInt(tn.toString())<1){
                throw new CompilationException("Index negative");
            }
        }
        return super.visitDeclareArena(ctx);
    }

    @Override
    public TypeForB314 visitIfInstr(B314Parser.IfInstrContext ctx) {
        if(!visit(ctx.exprD()).isBoolean()){
            throw new CompilationException("Condition of if must be boolean");
        }
        /*
        if(ctx.exprD().ID() != null) {
            if (scope.getFunctionScope(ctx.exprD().ID().toString()) != null) {
                Integer value = (Integer)scope.dictionnaryOfParameters().get(ctx.exprD().ID().toString()).toArray()[0];
                for (Integer entry : scope.dictionnaryOfParameters().get(ctx.exprD().ID().toString())) {
                    if (entry != value)
                        throw new CompilationException("Wrong number of parameters calling function");
                }
            }
        }*/
        for(B314Parser.InstructionContext instr : ctx.instruction()){
            visit(instr);
        }
        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitWhileInstr(B314Parser.WhileInstrContext ctx) {
        if(!visit(ctx.exprD()).isBoolean()){
            throw new CompilationException("Condition of while must be boolean");
        }
        for(B314Parser.InstructionContext instr : ctx.instruction()){
            visit(instr);
        }
        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitIfInstrWorld(B314Parser.IfInstrWorldContext ctx ){
        if(!visit(ctx.exprD()).isBoolean()){
            throw new CompilationException("Condition of if must be boolean");
        }
        return new TypeForB314(Void.class);
    }


    @Override
    public TypeForB314 visitWhileInstrWorld(B314Parser.WhileInstrWorldContext ctx) {
        if(!visit(ctx.exprD()).isBoolean()){
            throw new CompilationException("Condition of while must be boolean");
        }
        return new TypeForB314(Void.class);
    }

    /**
     * Register a variable in the global scope
     * @param ctx the variable declaration
     * @return the type of the variable declaration
     */
    @Override
    public TypeForB314 visitVarDecl(B314Parser.VarDeclContext ctx){
        String varName = ctx.ID().toString();
        ParseTree type = ctx.type().getChild(0);
        Class result;
        if(type.getClass() == B314Parser.ScalarContext.class){
            LOG.trace("Type of scalar.");
            ParseTree scalar = type.getChild(0);
            result = TypeUtilities.Instance().determineScalarType(scalar.getText());
            scope.putType(varName, result);
        }else{
            LOG.trace("Type of array");
            ParseTree arrayScalar = type.getChild(0);
            ArrayList<Integer> size = TypeUtilities.Instance().determineSize(type);
            LOG.trace("Sizes: "+size);
            ParseTree arrayType = arrayScalar.getChild(0);
            result = TypeUtilities.Instance().determineScalarType(arrayType.getText());
            scope.putArray(varName, result, size);
        }

        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitNameOfContent(B314Parser.NameOfContentContext ctx) {
        return new TypeForB314(Square.class);
    }

    @Override
    public TypeForB314 visitComputeExpr(B314Parser.ComputeExprContext ctx) {
        visit(ctx.exprD());
        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitClauseWhen(B314Parser.ClauseWhenContext ctx) {
        if(!visit(ctx.exprD()).isBoolean()){
            throw new CompilationException("Condition of when must be boolean");
        }
        String name = "when@"+ctx.exprD().getText();
        scope.startWhen(name);
        super.visitClauseWhen(ctx);
        scope.endWhen();
        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitClauseDefault(B314Parser.ClauseDefaultContext ctx) {
        String name = "when@"+ctx.DEFAULT().getText();
        scope.startWhen(name);
        super.visitClauseDefault(ctx);
        scope.endWhen();
        return new TypeForB314(Void.class);
    }

    @Override
    public TypeForB314 visitNameOfExprCase(B314Parser.NameOfExprCaseContext ctx) {
        TypeForB314 i = visitExprDWithStack(ctx.exprD(0), new Stack());
        TypeForB314 j = visitExprDWithStack(ctx.exprD(1), new Stack());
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
        //STORE LOCAL DECLARATIONS IN FUNCTION SCOPE
        scope.startFunction(ctx.ID().getText());
        fetchFuncDecl(ctx.varDecl().stream().collect(Collectors.toList()),"Checking in-function declaration ");
        fetchFuncDecl(ctx.varFuncDecl().stream().collect(Collectors.toList()),"Checking function parameters " );
        //scope.dictionnaryOfParameters(ctx.ID().toString(),ctx.varFuncDecl().size());
        //COMPARE RETURN TYPE AND ANNOUNCED RETURN TYPE
        TypeForB314 returned;
        if(ctx.exprD()==null){
            returned = TypeForB314.NOTHING;
        }else {
            returned = visit(ctx.exprD());
        }
          if(ctx.RETURN() != null && returned != null) {
              if (!returned.equals(type)) {
                  throw new CompilationException("Bad return type for function! Declared " + type + " but returned " + returned);
              }
              //CHECK FUNCTION INSTRUCTIONS
              for(B314Parser.InstructionContext instr : ctx.instruction()){
                  visit(instr);
              }
          }

        scope.endFunction();

        return type;
    }


    /**
     * @requires ctx != null
     * @effects throws CompilationException if one clause is missing in import declaration
     * @return new type in B314 language
     */
    @Override
   public TypeForB314 visitImpDecl(B314Parser.ImpDeclContext ctx){
        if(ctx != null) {
            if (importOnce != true) {
                if (ctx.IMPORT() == null) throw new CompilationException("Missing import clause");
                if (ctx.fileDecl().fileName().ID() == null) throw new CompilationException("Missing filename");
                if (ctx.fileDecl().EXTENSION() == null) throw new CompilationException("Missing extension");
                importOnce = true;
            } else throw new CompilationException("Multiple import");
        }

        return new TypeForB314(Void.class);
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
        LOG.trace("visit AND "+getChildCount(ctx));
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfOr(B314Parser.NameOfOrContext ctx) {
        LOG.trace("visit OR "+getChildCount(ctx));
        return new TypeForB314(Boolean.class);
    }

    @Override
    public TypeForB314 visitNameOfLessthan(B314Parser.NameOfLessthanContext ctx) {
        LOG.trace("visit LESSTHAN "+getChildCount(ctx));
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfgreaterthan(B314Parser.NameOfgreaterthanContext ctx) {
        LOG.trace("visit GREATERTHAN "+getChildCount(ctx));
        return new TypeForB314(Integer.class);
    }

    @Override
    public TypeForB314 visitNameOfEquals(B314Parser.NameOfEqualsContext ctx) {
        LOG.trace("visit EQUALS "+getChildCount(ctx));
        return new TypeForB314(Integer.class);
    }

    private Global Scope() {
        return scope;
    }

    private void Scope(Global scope) { this.scope = scope; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TypeVisitor)) return false;
        TypeVisitor that = (TypeVisitor) o;
        return Objects.equals(Scope(), that.Scope());
    }

    @Override
    public int hashCode() {
        return Objects.hash(Scope());
    }

    private int getChildCount(B314Parser.OperatorContext ctx){
        if(ctx == null) throw new NullPointerException();
        return ctx.parent.getParent().getChildCount();
    }

    private void fetchFuncDecl (List<ParserRuleContext> ctx, String log) {
        ctx.stream().forEach(item -> {
            LOG.trace(log + item.getText());
            visit(item);
        });
    }

}