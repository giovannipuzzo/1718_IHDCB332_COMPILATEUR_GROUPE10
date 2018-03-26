package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.utilities.TypeUtilities;

import java.lang.reflect.Type;

/**
 * represents type in B314 language
 */
public class TypeForB314 extends Pushable{
    public static final TypeForB314 NOTHING = new TypeForB314();
    private Class type;

    private TypeForB314() {
        this.type = Void.class;
    }
    public TypeForB314(Class type) { this.setForB314(type); }

    /**
     * Get the primitive type of the class
     * @return the primitive type (void or integer or boolean or square)
     */
    public Class getForB314 () {
        return this.type;
    }

    /**
     * Set the type of the class
     * @param type The type of the class, Integer or Boolean or Square or Void
     * @throws CompilationException if the type is null or invalid
     */
    private void setForB314 (Class type) {
        if (type == null)
            throw new CompilationException("Type is null.");
        else if (TypeUtilities.getInstance().isCorrectType(type)
                || type.equals(Void.class))
            this.type = type;
        else
            throw new CompilationException("Wrong data type : "+type.getCanonicalName()+" is not a allowed type.");
    }
public boolean isSameType(TypeForB314 type){
        return (isInteger() && type.isInteger()) || (isBoolean() && type.isBoolean()) || (isSquare() && type.isSquare());
}
    /**
     *
     * @return
     */
    @Override
    public String toString(){
        return "TYPE_"+type.getSimpleName();
    }

    /***
     *
     * @param t
     * @return
     */
    @Override
    public boolean equals(Object t){
        if(!(t instanceof TypeForB314)){
            return false;
        }
        TypeForB314 type = (TypeForB314)t;
        return type.getForB314() == this.getForB314();
}

    /**
     * Check if type is integer
     * @return true if integer or false if not
     */
    public boolean isInteger() {
        return type == Integer.class;
    }/**
     * Check if type is boolean
     * @return true if boolean or false if not
     */
    public boolean isBoolean(){
        return type == Boolean.class;
    }/**
     * Check if type is square
     * @return true if square or false if not
     */
    public boolean isSquare(){
        return type == Square.class;
    }
}
