package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.PrinterUtilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * A Stack is a type and operator analyzer. It put on a stack each operator and each type, and then simplify the equation with operator priorities to obtain a final type.
 */
public class Stack {

    private static String[] operators ={"%", "/", "*", "-", "+", ">", "<", "=", "or", "and", "not"};//List of operators in order
    private TypeForB314 resolved=null;
    private ArrayList<Pushable> stack;
    private static final Logger LOG = LoggerFactory.getLogger(Stack.class);

    /**
     * Creates an empty Stack
     */
    public Stack(){
        stack = new ArrayList<>();
    }

    public TypeForB314 getResolved() {
        return resolved;
    }

    /**
     * Add a type to the Stack
     * @param typeForB314 The type to be added
     */
    public void addType(TypeForB314 typeForB314) {
        stack.add(typeForB314);
    }

    /**
     * Add an operator to the Stack
     * @param oper The operator to be added
     */
    public void addOperator(Operator oper){
        stack.add(oper);
    }

    /**
     * Decompose reduces the Stack by simplification to a unique item.
     * @return The type of the remaining item
     */
    public TypeForB314 decompose() {
        decomposeStack();
        if(stack.size()>1){
            throw new CompilationException("Stack corruption during parsing");
        }
        resolved = (TypeForB314) stack.get(0);
        LOG.trace("END OF LINE");
        LOG.trace("RESOLVED: "+resolved);
        return resolved;
    }

    /**
     *
     */
    private void decomposeStack() {
        LOG.trace("Stack "+this+": "+stack);
        for (String s : operators) {
            int index = 0;
            LOG.trace("Stack before operator "+s+" "+stack);
            while( index < stack.size()){
                if(stack.get(index).toString().equals(s)){
                    switch (s){
                        case "%":
                        case "/":
                        case "*":
                        case "-":
                        case "+":
                            removeStack(index);
                            equalsType(index,s,new TypeForB314(Integer.class));
                            removeStack(index);
                            break;
                        case ">":
                        case "<":
                            removeStack(index);
                            equalsType(index,s,new TypeForB314(Integer.class));
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case "=":
                            removeStack(index);
                            if(!(stack.get(index).equals(stack.get(index - 1)))){
                                incompatibleType(index,s);
                            }
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case "or":
                        case "and":
                            removeStack(index);
                            if(stack.get(index).toString().equals("not")){
                               removeStack(index);
                               isBooleanStack(index,s);
                            }
                            equalsType(index,s,new TypeForB314(Boolean.class));
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case "not":
                            removeStack(index);
                            isBooleanStack(index,s);
                            break;

                    }
                }else {
                    index++;
                }


            }
            LOG.trace("Stack after: "+stack);
        }
    }

    private void removeStack(int index){
        if(index >=0) stack.remove(index);
        else throw new CompilationException("Stack index negative");
    }

    private void setStack(int index, Class type) {
        stack.set(index -1, new TypeForB314(type));
    }

    private void equalsType(int index,String s,TypeForB314 type) {
        LOG.trace("Type "+stack.get(index)+" = "+stack.get(index-1)+" = "+type);
        if(!(((TypeForB314)stack.get(index)).isSameType(((TypeForB314)stack.get(index-1))) && ((TypeForB314)stack.get(index)).isSameType(type)&& ((TypeForB314)stack.get(index-1)).isSameType(type))){
            incompatibleType(index,s);
        }
    }

    private void incompatibleType(int index , String s){
        throw new CompilationException(operatorMessage(index,s)+" and "+
                stack.get(index-1).toString());
    }

    private  void isBooleanStack(int index,String s) {
        if(!type(index,new TypeForB314(Boolean.class))){
            throw new CompilationException(operatorMessage(index,s));
        }
    }

    private String operatorMessage(int index, String s){
        return "Operator "+s+" used for incompatible type: "+stack.get(index).toString();
    }

    private boolean type (int index ,TypeForB314 type) {
        return ((TypeForB314)stack.get(index)).isSameType(type);
    }
}
