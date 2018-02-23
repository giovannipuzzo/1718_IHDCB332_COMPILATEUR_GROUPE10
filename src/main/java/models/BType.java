package models;

import Utilities.TypeUtilities;
import Exception.CompilationException;

/**
 * represents type in B314 language
 */
public class BType {
    public static final BType VOID = new BType();

    private Class type;

    private BType() {
        this.type = Void.class;
    }
    public BType(Class type) {
        this.setType(type);
    }

    private void setType (Class type) {
        if (type == null)
            throw new CompilationException("BType is null.");
        else if (TypeUtilities.getInstance().isCorrectType(type)
                || type.equals(Void.class))
            this.type = type;
        else
            throw new CompilationException("Wrong data type : "+type.getCanonicalName()+" is not a allowed type.");
    }

    public Class getType () {
        return this.type;
    }
}
