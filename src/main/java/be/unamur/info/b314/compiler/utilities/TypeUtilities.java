package be.unamur.info.b314.compiler.utilities;

public class TypeUtilities {
    private static final TypeUtilities instance = new TypeUtilities();

    private TypeUtilities() {}

    public static TypeUtilities getInstance () {
        return instance;
    }

    public boolean isCorrectType (Class value) {
        return this.isBooleanType(value) || this.isIntegerType(value);
    }

    public boolean isBooleanType(Class type) {
        return type.equals(Boolean.class);
    }
    public boolean isIntegerType(Class type) {
        return type.equals( Integer.class);
    }

}
