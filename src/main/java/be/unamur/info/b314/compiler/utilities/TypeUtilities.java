package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.B314Parser;
import be.unamur.info.b314.compiler.exception.CompilationException;
import be.unamur.info.b314.compiler.models.Square;
import org.antlr.v4.runtime.tree.ParseTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    public Class determineScalarType(ParseTree tree){
        LOG.trace("Type name: "+tree.getClass().getTypeName());
        LOG.trace("Text: "+tree.getText());
        if(tree.getClass() == B314Parser.IntContext.class){
            return Integer.class;
        }else{
            if(tree.getClass()==B314Parser.BoolContext.class){
                return Boolean.class;
            }else{
                if(tree.getClass()==B314Parser.NameOfSquareContext.class){
                    return Square.class;
                }
                else {
                    throw new CompilationException(tree.getText()+" is not a known type.");
                }
            }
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

}
