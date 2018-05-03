package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * A Stack is a type and operator analyzer. It put on a stack each operator and each type, and then simplify the equation with operator priorities to obtain a final type.
 */
public class Stack {

    private static String[] operators ={
            Properties.MODULO,
            Properties.DIVISION,
            Properties.MULTI,
            Properties.MINUS,
            Properties.PLUS,
            Properties.GREATERTHAN,
            Properties.LESSTHAN,
            Properties.EQUALS,
            Properties.OR,
            Properties.AND,
            Properties.NOT
    };//List of operators in order

    private TypeForB314 resolved=null;
    private ArrayList<Pushable> stack;
    private static final Logger LOG = LoggerFactory.getLogger(Stack.class);

    /**
     * Creates an empty Stack
     */
    public Stack(){
        stack = new ArrayList<>();
    }

    /**
     * Get the type computed by the stack
     * @return resolved the type computed
     */
    public TypeForB314 getResolved() {
        return resolved;
    }

    public void setResolved(TypeForB314 resolved) {
        this.resolved = resolved;
    }
    /**
     * Add a type to the Stack
     * @param typeForB314 The type to be added
     */
    public void addType(TypeForB314 typeForB314) {
        stack().add(typeForB314);
    }

    /**
     * Add an operator to the Stack
     * @param oper The operator to be added
     */
    public void addOperator(Operator oper){
        stack().add(oper);
    }

    /**
     * Decompose reduces the Stack by simplification to a unique item.
     * @return The type of the remaining item
     */
    public TypeForB314 decompose() {
        decomposeStack();
        if(stack().size()>1){
            throw new CompilationException("Stack corruption during parsing");
        }
        if(stack().size() > 0) {
            setResolved((TypeForB314) stack().get(0));
        }
        LOG.trace("END OF COMPUTING");
        LOG.trace("RESOLVED: "+getResolved());
        return getResolved();
    }

    /**
     *
     */
    private void decomposeStack() {
        LOG.trace("Stack "+this+": "+stack());
        for (String s : operators) {
            int index = 0;
            while( index < stack().size()){
                if(stack().get(index).toString().equals(s)){
                    LOG.trace("Stack before operator "+s+" "+stack());
                    switch (s){
                        case Properties.MODULO:
                        case Properties.DIVISION:
                        case Properties.MULTI:
                        case Properties.MINUS:
                        case Properties.PLUS:
                            removeStack(index);                                     //REMOVE OPERATOR
                            equalsType(index,s,new TypeForB314(Integer.class));     //CHECK INTEGER AFTER OPERATOR
                            removeStack(index);                                     //REMOVE LAST INTEGER -> ORIGINAL INTEGER REMAINING
                            break;
                        case Properties.GREATERTHAN:
                        case Properties.LESSTHAN:
                            removeStack(index);                                     //REMOVE OPERATOR
                            equalsType(index,s,new TypeForB314(Integer.class));     //CHECK COMPARISON BETWEEN INTEGER
                            setStack(index,Boolean.class);                          //CHANGE TYPE FOR INTEGER
                            removeStack(index);                                     //REMOVE LAST INTEGER
                            break;
                        case Properties.EQUALS:
                            removeStack(index);                                     //REMOVE THE OPERATOR
                            if(!(stack().get(index).equals(stack().get(index - 1)))){
                                incompatibleType(index,s);                          //CHECK BOTH TYPE ARE THE SAME
                            }
                            setStack(index,Boolean.class);                          //SET FIRST ELEMENT AS BOOLEAN
                            removeStack(index);                                     //REMOVE SECOND ELEMENT
                            break;
                        case Properties.OR:
                        case Properties.AND:
                            removeStack(index);                                     //REMOVE THE OPERATOR
                            if(stack().get(index).toString().equals("not")){        //IF NOT REMOVE IT (doesn't change type)
                               removeStack(index);                                  //
                               isBooleanStack(index,s);                             //CHECK BOOLEAN
                            }
                            equalsType(index,s,new TypeForB314(Boolean.class));     //CHECK BOOLEAN
                            setStack(index,Boolean.class);                          //SET AS BOOLEAN
                            removeStack(index);                                     //REMOVE SECOND ELEMENT
                            break;
                        case Properties.NOT:
                            removeStack(index);                                     //REMOVE THE NOT
                            isBooleanStack(index,s);                                //ASSERT NOT IS FOLLOWED BY BOOLEAN
                            break;

                    }
                    LOG.trace("Stack after: "+stack());
                }else {
                    index++;
                }


            }
        }
    }

    private void removeStack(int index){
        if(index >=0) stack().remove(index);
        else throw new CompilationException("Stack index negative");
    }

    private void setStack(int index, Class type) {
        stack().set(index -1, new TypeForB314(type));
    }

    private void equalsType(int index,String s,TypeForB314 type) {
        LOG.trace("Type "+stack().get(index)+" = "+stack().get(index-1)+" = "+type);
        if(!(((TypeForB314)stack().get(index)).isSameType(((TypeForB314)stack().get(index-1))) && ((TypeForB314)stack().get(index)).isSameType(type)&& ((TypeForB314)stack().get(index-1)).isSameType(type))){
            incompatibleType(index,s);
        }
    }

    private void incompatibleType(int index , String s){
        throw new CompilationException(operatorMessage(index,s)+" and "+
                stack().get(index-1).toString());
    }

    private  void isBooleanStack(int index,String s) {
        if(!type(index,new TypeForB314(Boolean.class))){
            throw new CompilationException(operatorMessage(index,s));
        }
    }

    private String operatorMessage(int index, String s){
        return "Operator "+s+" used for incompatible type: "+stack().get(index).toString();
    }

    private boolean type (int index ,TypeForB314 type) {
        return ((TypeForB314)stack().get(index)).isSameType(type);
    }

    private ArrayList<Pushable> stack() {
        return stack;
    }
}
