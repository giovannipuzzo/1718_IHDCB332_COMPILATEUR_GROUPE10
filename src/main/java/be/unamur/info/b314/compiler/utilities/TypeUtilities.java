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
    //private ArrayList<Integer> size = new ArrayList<>();
    private static final Logger LOG = LoggerFactory.getLogger(TypeUtilities.class);
    private TypeUtilities() {}

    /**
     * Get a static access to the utilities
     * @return an instance of TypeUtilities
     */
    public static TypeUtilities getInstance () {
        return instance;
    }

    /**
     * Check if value is of an accepted type
     * @param value the Class to check
     * @return true if the type is valid, false if not.
     */
    public boolean isCorrectType (Class value) {
        return this.isBooleanType(value) || this.isIntegerType(value) || this.isSquareType(value);
    }

    /**
     * Util class checking if class if type scalar or no
     * @param text the string from grammar
     * @return the primitive class of the scalar
     * @throws CompilationException if the type is unknown
     */
    public Class determineScalarType(String text){
        switch (text){
            case Properties.INTEGER:
                return Integer.class;
            case Properties.BOOL:
                return Boolean.class;
            case Properties.EQUARE:
                return Square.class;
            default:
                throw new CompilationException(text+" is not a known type.");

        }
    }

    /**
     * Check if a primitive type is boolean
     * @param type the class to check
     * @return true if boolean, false if not
     */
    public boolean isBooleanType(Class type) {
        return type.equals(Boolean.class);
    }

    /**
     * Check if a primitive type is integer
     * @param type the class to check
     * @return true if integer, false if not
     */
    public boolean isIntegerType(Class type) {
        return type.equals( Integer.class);
    }/**
     * Check if a primitive type is square
     * @param type the class to check
     * @return true if square, false if not
     */
    public boolean isSquareType(Class type){
        return type.equals(Square.class);
    }

    /**
     * Determine the sizes of an array
     * @param type the ParseTree containing the type
     * @return an ArrayList of Integer containing an integer by dimension representing its size.
     * @throws  CompilationException if the size is not between 1 and 2
     */
    public ArrayList<Integer> determineSize(ParseTree type) {
        ArrayList<Integer> size = new ArrayList<>();
        switch (type.getChildCount()){
            case 4:
                add(2,type, size);
                LOG.trace("Dimension: "+size.get(0));
                break;
            case 6:
                add(2,type, size);
                add(4,type, size);
                LOG.trace("Dimensions: "+size.get(0)+", "+size.get(1));
                break;
            default:
                throw new CompilationException("Table dimension not between 1 and 2.");
        }
        return size;
    }

    private boolean add(int index ,ParseTree type, ArrayList<Integer> size){
        if(type != null && size != null) return size.add(Integer.parseInt(type.getChild(index).getText()));
        else throw new CompilationException("ArrayList null");
    }


}
