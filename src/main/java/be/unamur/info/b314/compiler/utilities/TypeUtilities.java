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


}
