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
        getStack().add(typeForB314);
    }

    /**
     * Add an operator to the Stack
     * @param oper The operator to be added
     */
    public void addOperator(Operator oper){
        getStack().add(oper);
    }

    /**
     * Decompose reduces the Stack by simplification to a unique item.
     * @return The type of the remaining item
     */
    public TypeForB314 decompose() {
        decomposeStack();
        if(getStack().size()>1){
            throw new CompilationException("Stack corruption during parsing");
        }
        setResolved((TypeForB314)getStack().get(0));
        LOG.trace("END OF LINE");
        LOG.trace("RESOLVED: "+getResolved());
        return getResolved();
    }

    /**
     *
     */
    private void decomposeStack() {
        LOG.trace("Stack "+this+": "+getStack());
        for (String s : operators) {
            int index = 0;
            LOG.trace("Stack before operator "+s+" "+getStack());
            while( index < getStack().size()){
                if(getStack().get(index).toString().equals(s)){
                    switch (s){
                        case Properties.MODULO:
                        case Properties.DIVISION:
                        case Properties.MULTI:
                        case Properties.MINUS:
                        case Properties.PLUS:
                            removeStack(index);
                            equalsType(index,s,new TypeForB314(Integer.class));
                            removeStack(index);
                            break;
                        case Properties.GREATERTHAN:
                        case Properties.LESSTHAN:
                            removeStack(index);
                            equalsType(index,s,new TypeForB314(Integer.class));
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case Properties.EQUALS:
                            removeStack(index);
                            if(!(getStack().get(index).equals(getStack().get(index - 1)))){
                                incompatibleType(index,s);
                            }
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case Properties.OR:
                        case Properties.AND:
                            removeStack(index);
                            if(getStack().get(index).toString().equals("not")){
                               removeStack(index);
                               isBooleanStack(index,s);
                            }
                            equalsType(index,s,new TypeForB314(Boolean.class));
                            setStack(index,Boolean.class);
                            removeStack(index);
                            break;
                        case Properties.NOT:
                            removeStack(index);
                            isBooleanStack(index,s);
                            break;

                    }
                }else {
                    index++;
                }


            }
            LOG.trace("Stack after: "+getStack());
        }
    }

    private void removeStack(int index){
        if(index >=0) getStack().remove(index);
        else throw new CompilationException("Stack index negative");
    }

    private void setStack(int index, Class type) {
        getStack().set(index -1, new TypeForB314(type));
    }

    private void equalsType(int index,String s,TypeForB314 type) {
        LOG.trace("Type "+getStack().get(index)+" = "+getStack().get(index-1)+" = "+type);
        if(!(((TypeForB314)getStack().get(index)).isSameType(((TypeForB314)getStack().get(index-1))) && ((TypeForB314)getStack().get(index)).isSameType(type)&& ((TypeForB314)getStack().get(index-1)).isSameType(type))){
            incompatibleType(index,s);
        }
    }

    private void incompatibleType(int index , String s){
        throw new CompilationException(operatorMessage(index,s)+" and "+
                getStack().get(index-1).toString());
    }

    private  void isBooleanStack(int index,String s) {
        if(!type(index,new TypeForB314(Boolean.class))){
            throw new CompilationException(operatorMessage(index,s));
        }
    }

    private String operatorMessage(int index, String s){
        return "Operator "+s+" used for incompatible type: "+getStack().get(index).toString();
    }

    private boolean type (int index ,TypeForB314 type) {
        return ((TypeForB314)getStack().get(index)).isSameType(type);
    }

    public ArrayList<Pushable> getStack() {
        return stack;
    }
}
