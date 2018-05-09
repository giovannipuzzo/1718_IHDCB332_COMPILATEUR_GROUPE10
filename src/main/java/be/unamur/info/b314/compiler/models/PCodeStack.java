package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.main.PCodeVisitor;
import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.PCodePrinter;
import be.unamur.info.b314.compiler.utilities.Properties;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * A PCodeStack is basically the construction of an exprD which will decomposed depending on operation priorities when all the components of the initial exprD will be loaded.
 */
public class PCodeStack {
    private static String[] operators = Stack.operators;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeStack.class);
    private PCodeVisitor pCodeVisitor;
    private int index;
    private ArrayList<Object> stack;
    public PCodeStack(PCodeVisitor pCodeVisitor){
        this.pCodeVisitor=pCodeVisitor;
        stack = new ArrayList<>();
    }

    /**
     * Add a sub exprD
     * @param parseTree the sub exprD that needs to be printed
     */
    public void addElement(ParseTree parseTree){
        stack.add(parseTree);
    }

    /***
     * add an Operator to process on operator priority later
     * @param operator the operator to process later
     */
   public void addOperator(Operator operator){
        stack.add(operator);
   }

    /**
     * Prints the different PCode instructions in the correct order, depending on operation priorities.
     */
    public void decompose(){
        LOG.trace("DECOMPOSE PCODE CALLED. CONTAINED IN STACK: "+stack);
        for (String s : operators) {
            index = 0;
            while( index < stack.size()){
                if(stack.get(index).toString().equals(s)){
                    LOG.trace("Match at index "+index);
                    LOG.trace("Stack before operator "+s+" "+stack);
                    switch (s){
                        case Properties.MODULO:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printMod(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.DIVISION:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printDiv(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.MULTI:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printMul(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.MINUS:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printSub(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.PLUS:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printAdd(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.GREATERTHAN:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printGreather(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.LESSTHAN:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printLess(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.EQUALS:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printEqualsValues(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.OR:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printOr();
                            break;
                        case Properties.AND:
                            processAndRemove();
                            pCodeVisitor.getPrinter().printAnd();
                            break;
                        case Properties.NOT:
                            pCodeVisitor.getPrinter().printNot();
                            processAndRemove();
                            break;

                    }
                    LOG.trace("Stack after: "+stack);
                }else {
                    index++;
                }

            }
        }
        if((stack.size()==1) && !(stack.get(0) instanceof Operator)){ // CASE JUST A CONSTANT WITHOUT OPERATOR
            LOG.trace("Simple element here.");
            pCodeVisitor.visit((ParseTree)stack.get(0));
            stack.remove(0);
        }
    }

    /**
     * The magic happens here
     */
    private void processAndRemove() {
        if(index > 0 && stack.size() > index +1 && !(stack.get(index-1) instanceof  Operator) && !(stack.get(index+1) instanceof  Operator)){
            pCodeVisitor.visit((ParseTree) stack.get(index-1));
            pCodeVisitor.visit((ParseTree) stack.get(index+1));
            stack.remove(index-1);
            stack.remove(index-1);
            stack.remove(index-1);
            index--;
        }else{
            if(stack.size()> index+1 && ! (stack.get(index+1) instanceof  Operator)){
                pCodeVisitor.visit((ParseTree) stack.get(index+1));
                stack.remove(index);
                stack.remove(index);
            }
            else{
                if(stack.size()==1){
                    stack.remove(index);
                }else {
                    if(index==0 && (stack.get(index+1)) instanceof Operator && (stack.get(index) instanceof  Operator)){
                        stack.remove(index);
                    }else {
                        if(index > 0 && index+1 == stack.size() && (stack.get(index)instanceof  Operator) && (stack.get(index-1) instanceof Operator)){
                            stack.remove(index);
                        }else {
                            pCodeVisitor.visit((ParseTree) stack.get(index - 1));
                            stack.remove(index - 1);
                            stack.remove(index - 1);
                            index--;
                        }
                    }
                }
            }
        }
    }

}
