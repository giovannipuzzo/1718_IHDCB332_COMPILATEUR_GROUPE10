package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Pushable;
import be.unamur.info.b314.compiler.models.Square;
import be.unamur.info.b314.compiler.models.TypeForB314;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

public class TypeUtilities {
    private static final TypeUtilities instance = new TypeUtilities();

    private static final Logger LOG = LoggerFactory.getLogger(TypeUtilities.class);
    private TypeUtilities() {}
    public static TypeUtilities getInstance () {
        return instance;
    }

    public boolean isCorrectType (Class value) {
        return this.isBooleanType(value) || this.isIntegerType(value) || this.isSquareType(value);
    }

    public Class determineScalarType(String text){
        switch (text){
            case "integer":
                return Integer.class;
            case "boolean":
                return Boolean.class;
            case "square":
                return Square.class;
            default:
                throw new CompilationException(text+" is not a known type.");

        }
    }

    public boolean isBooleanType(Class type) {
        return type.equals(Boolean.class);
    }
    public boolean isIntegerType(Class type) {
        return type.equals( Integer.class);
    }
    public boolean isSquareType(Class type){
        return type.equals(Square.class);
    }

    public ArrayList<Integer> determineSize(ParseTree type) {
        ArrayList<Integer> size = new ArrayList<>();
        switch (type.getChildCount()){
            case 4:
                size.add(Integer.parseInt(type.getChild(2).getText()));
                LOG.trace("Dimension: "+size.get(0));
                break;
            case 6:
                size.add(Integer.parseInt(type.getChild(2).getText()));
                size.add(Integer.parseInt(type.getChild(4).getText()));
                LOG.trace("Dimensions: "+size.get(0)+", "+size.get(1));
                break;
            default:
                throw new CompilationException("Table dimension not between 1 and 2.");
        }
        return size;
    }

    private static String[] operators ={"%", "/", "*", "-", "+", ">", "<", "=", "or", "and", "not"};//List of operators in order

    public static void decompose(ArrayList<Pushable> stack, int from, int to) {
        for (String s : operators) {

            int index = from;
            LOG.trace("Stack before: "+stack);
        LOG.trace("Now checking "+s + " from "+from+" to "+to);
        while( index < to){
            if(stack.get(index).toString().equals(s)){

                switch (s){
                    case "%":
                    case "/":
                    case "*":
                    case "-":
                    case "+":
                        stack.remove(index);
                        to--;
                        if(!(stack.get(index).equals(stack.get(index - 1)) && ((TypeForB314)stack.get(index)).isInteger())){
                            throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                            stack.get(index-1).toString());
                        }
                        stack.remove(index);
                        to--;
                        break;
                    case ">":
                    case "<":
                        stack.remove(index);
                        to--;
                        if(!(stack.get(index).equals(stack.get(index - 1)) && ((TypeForB314)stack.get(index)).isInteger())){
                            throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                    stack.get(index-1).toString());
                        }
                        stack.set(index -1, new TypeForB314(Boolean.class));
                        stack.remove(index);
                        to--;
                        break;
                    case "=":
                        stack.remove(index);
                        to--;
                        if(!(stack.get(index).equals(stack.get(index - 1)))){
                            throw new CompilationException("Operator "+s+" used for incompatible types: "+stack.get(index).toString()+" and "+
                                    stack.get(index-1).toString());
                        }
                        stack.set(index -1, new TypeForB314(Boolean.class));
                        stack.remove(index);
                        to--;
                        break;
                    case "or":
                    case "and":
                        stack.remove(index);
                        to--;
                        if(stack.get(index).toString().equals("not")){
                            stack.remove(index);
                            to--;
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
                        to--;
                        break;
                    case "not":
                        stack.remove(index);
                        to--;
                        if(!((TypeForB314)stack.get(index)).isBoolean()){
                            throw new CompilationException("Operator "+s+" used for incompatible type: "+stack.get(index).toString());
                        }
                        break;

                }
            }
            index++;


        }
            LOG.trace("Stack after: "+stack);
        }
    }
}
