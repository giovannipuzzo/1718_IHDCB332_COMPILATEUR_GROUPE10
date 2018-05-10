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
    private boolean invert;
    private ArrayList<Object> stack;
    private Object type;
    public PCodeStack(PCodeVisitor pCodeVisitor){
        this.pCodeVisitor=pCodeVisitor;
        stack = new ArrayList<>();
        invert=false;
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
        LOG.trace("DECOMPOSE PCODE CALLED. CONTAINED IN STACK: "+listToString(stack));
        for (String s : operators) {
            index = 0;
            while( index < stack.size()){
                if(stack.get(index).toString().equals(s)){
                    LOG.trace("Match at index "+index);
                    LOG.trace("Stack before operator '"+s+"': "+listToString(stack));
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
                            if(invert)
                                pCodeVisitor.getPrinter().printLess(PCodePrinter.PCodeTypes.Int);
                            else
                                pCodeVisitor.getPrinter().printGreather(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.LESSTHAN:
                            processAndRemove();
                            if(invert)
                                pCodeVisitor.getPrinter().printGreather(PCodePrinter.PCodeTypes.Int);
                            else
                                pCodeVisitor.getPrinter().printLess(PCodePrinter.PCodeTypes.Int);
                            break;
                        case Properties.EQUALS:
                            processAndRemove();
                            if(type instanceof PCodePrinter.PCodeTypes){
                                LOG.trace("Found type!");
                                pCodeVisitor.getPrinter().printEqualsValues((PCodePrinter.PCodeTypes) type);
                            }else{
                                LOG.trace("Assumed integer.");
                                pCodeVisitor.getPrinter().printEqualsValues(PCodePrinter.PCodeTypes.Int);
                            }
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
                    invert=false;
                    LOG.trace("Stack after: "+listToString(stack));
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
            /*if(index-3 >=0 && (stack.get(index-2) instanceof  Operator) && (stack.get(index-3) instanceof ParseTree)){
                type=pCodeVisitor.visit((ParseTree) stack.get(index-3));
                stack.remove(index-3);
                index--;
            }*/
            LOG.trace("case A: x oper y");
            type = pCodeVisitor.visit((ParseTree) stack.get(index-1));
            LOG.trace("OOOO:"+type);
            type = pCodeVisitor.visit((ParseTree) stack.get(index+1));
            LOG.trace("OOOO:"+type);
            stack.remove(index-1);
            stack.remove(index-1);
            stack.remove(index-1);
            index--;
        }else{
            if(stack.size()> index+1 && ! (stack.get(index+1) instanceof  Operator)){
                LOG.trace("case B: oper y");
                type = pCodeVisitor.visit((ParseTree) stack.get(index+1));
                stack.remove(index);
                stack.remove(index);
            }
            else{
                if(stack.size()==1){
                    LOG.trace("case C: oper");
                    stack.remove(index);
                }else {
                    if(index==0 && (stack.get(index+1)) instanceof Operator && (stack.get(index) instanceof  Operator)){
                        LOG.trace("case D: ->oper oper");
                        stack.remove(index);
                    }else {
                        if(index > 0 && index+1 == stack.size() && (stack.get(index)instanceof  Operator) && (stack.get(index-1) instanceof Operator)){
                            LOG.trace("case E: oper oper<-");
                            stack.remove(index);
                        }else {/*
                            if(index > 0 && stack.size() > index +1 && (stack.get(index-1) instanceof  Operator) && (stack.get(index+1) instanceof  Operator)){
                                LOG.trace("case G: oper oper<- oper");
                                stack.remove(index);
                            }else {*/
                                LOG.trace("case F: x oper");
                                invert = true;
                                type = pCodeVisitor.visit((ParseTree) stack.get(index - 1));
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

    /**
     * Print the ArrayList on a more understandable way
     * @param list the list to print (of Operators and ParseTree)
     * @return the string containing the list of all the elements of the ArrayList
     */
    public String listToString(ArrayList<Object> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Object o: list) {
            if(o instanceof Operator){
                stringBuilder.append(o.toString());
            }else{
                if(o instanceof ParseTree){
                    stringBuilder.append(((ParseTree)o).getText());
                }else{
                    stringBuilder.append("?????"+o.toString()+"?????");
                }
            }
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

}
