package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.utilities.Operator;
import be.unamur.info.b314.compiler.utilities.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

public class PCodeStack {
    public static String[] operators = Stack.operators;
    private static final Logger LOG = LoggerFactory.getLogger(PCodeStack.class);

    private ArrayList<Object> stack;
    public PCodeStack(){
        stack = new ArrayList<>();
    }

    public void addElement(Object o){
        stack.add(o);
    }
   public void addOperator(Operator operator){
        stack.add(operator);
   }

    public void decompose(){
        LOG.trace("DECOMPOSE PCODE CALLED. CONTAINED IN STACK: "+stack);
        for (String s : operators) {
            int index = 0;
            while( index < stack.size()){
                if(stack.get(index).toString().equals(s)){
                    LOG.trace("Stack before operator "+s+" "+stack);
                    switch (s){
                        case Properties.MODULO:
                        case Properties.DIVISION:
                        case Properties.MULTI:
                        case Properties.MINUS:
                        case Properties.PLUS:
                            stack.remove(index);
                            stack.remove(index);
                            break;
                        case Properties.GREATERTHAN:
                        case Properties.LESSTHAN:
                            stack.remove(index);
                            stack.remove(index);
                            break;
                        case Properties.EQUALS:
                            stack.remove(index);
                            stack.remove(index);
                            break;
                        case Properties.OR:
                        case Properties.AND:
                            stack.remove(index);
                            stack.remove(index);
                            break;
                        case Properties.NOT:
                            stack.remove(index);
                            stack.remove(index);
                            break;

                    }
                    LOG.trace("Stack after: "+stack);
                }else {
                    index++;
                }


            }
        }
    }

}
