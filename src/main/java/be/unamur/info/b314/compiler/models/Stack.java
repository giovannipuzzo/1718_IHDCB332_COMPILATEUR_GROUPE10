package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.utilities.Operator;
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
                            stack.remove(index);
                            if(!(stack.get(index).equals(stack.get(index - 1)) && ((TypeForB314)stack.get(index)).isInteger())){
                                throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                        stack.get(index-1).toString());
                            }
                            stack.remove(index);
                            break;
                        case ">":
                        case "<":
                            stack.remove(index);
                            if(!(stack.get(index).equals(stack.get(index - 1)) && ((TypeForB314)stack.get(index)).isInteger())){
                                throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                        stack.get(index-1).toString());
                            }
                            stack.set(index -1, new TypeForB314(Boolean.class));
                            stack.remove(index);
                            break;
                        case "=":
                            stack.remove(index);
                            if(!(stack.get(index).equals(stack.get(index - 1)))){
                                throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                        stack.get(index-1).toString());
                            }
                            stack.set(index -1, new TypeForB314(Boolean.class));
                            stack.remove(index);
                            break;
                        case "or":
                        case "and":
                            stack.remove(index);
                            if(stack.get(index).toString().equals("not")){
                                stack.remove(index);
                                if(!((TypeForB314)stack.get(index)).isBoolean()){
                                    throw new CompilationException("Operator "+s+" used for incompatible type: "+stack.get(index).toString());
                                }
                            }
                            if(!(stack.get(index).equals(stack.get(index - 1)) && ((TypeForB314)stack.get(index)).isBoolean())){
                                throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                        stack.get(index-1).toString());
                            }
                            stack.set(index -1, new TypeForB314(Boolean.class));
                            stack.remove(index);
                            break;
                        case "not":
                            stack.remove(index);
                            if(!((TypeForB314)stack.get(index)).isBoolean()){
                                throw new CompilationException("Operator "+s+" used for incompatible type: "+stack.get(index).toString());
                            }
                            break;

                    }
                }else {
                    index++;
                }


            }
            LOG.trace("Stack after: "+stack);
        }
    }

    /**
     *
     * @return
     */
    public static String[] getOperators() {
        return operators;
    }

    /**
     *
     * @param operators
     */
    public static void setOperators(String[] operators) {
        Stack.operators = operators;
    }

    /**
     *
     * @param resolved
     */
    public void setResolved(TypeForB314 resolved) {
        this.resolved = resolved;
    }

    /**
     *
     * @return
     */
    public ArrayList<Pushable> getStack() {
        return stack;
    }

    /**
     *
     * @param stack
     */
    public void setStack(ArrayList<Pushable> stack) {
        this.stack = stack;
    }

}
