package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a context
 */
public class Scope {
    private int current;
    private static final Logger LOG = LoggerFactory.getLogger(Scope.class);
    private final Map<String,Integer> symbolTable;
    private Map<String,Class> typeTable;
    private Map<String,ArrayList<Integer>>  sizeOfArray;
    private int funcnumberOfParameters;
    private int callFuncNumberOfparameters;

    /**
     * Create an empty scope
     */
    public Scope(){
        this.symbolTable = new HashMap<>();
        this.typeTable = new HashMap<>();
        this.sizeOfArray = new HashMap<>();
        this.current = 0;
    }
    /**
     *
     * @param varName
     */
    public void putVar(String varName) {
        if(symbolTable().containsKey(varName)) {
            throwAlreadyUsedException(varName);
        }
        else {
            symbolTable().put(varName, current());
            current(current()+1);
        }
    }
    /**
     * Get the size of an array
     * @param varName the name of the array
     * @return an ArrayList of Integer containing the size of each dimension of the array. The size of the ArrayList is the number of dimension of the array.
     * @throws CompilationException if the variable doesn't exist or hasn't a size
     */
    public ArrayList<Integer> getSizeOfArray(String varName) {
        if(!typeTable().containsKey(varName)){
            throw new CompilationException("Array "+varName+" has not been declared.");
        }
        if(!arraySizeTable().containsKey(varName)) {
            throw new CompilationException("Array "+varName+ " doesn't have a size.");
        }else{
            return arraySizeTable().get(varName);
        }
    }
    /**
     * Check if a variable is an array
     * @param name the name of the variable to check
     * @return true if array, false if not
     */
    public boolean isArray(String name){ return ((name != null && !name.isEmpty()) && arraySizeTable().containsKey(name)); }
    /**
     * Check if a symbol is defined
     * @param varName the symbol to research
     * @return true if the symbol exists, false if not
     */
    public boolean isDefined(String varName){ return (varName != null && !varName.isEmpty() && symbolTable().containsKey(varName)); }
    /**
     * Register an array with a name, a type and a size.
      * @param varName the name of the array to register
     * @param type the type of the array to register
     * @param size an ArrayList of Integer containing each size of each dimension
     * @throws CompilationException when the array size is not between 1 and 2 and if the name has already been registered
     */
    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        putType(varName, type);
        if(size==null || size.size() > 2 || size.size() < 1){
            throw new CompilationException("Array size dimension not 1 or 2.");
        }else{
            arraySizeTable().put(varName, size);
        }
    }
    /**
     * Register a variable with a type
     * @param varName the name of the variable
     * @param type the type of the variable
     * @throws CompilationException if the name of the variable has already been registered
     */
    public void putType(String varName, Class type) {
        LOG.trace("Saving "+varName+" as "+type.getTypeName() + " in "+System.identityHashCode(typeTable()));
        putVar(varName);
        if(typeTable().containsKey(varName)){
            throwAlreadyUsedException(varName);
        }else{
            typeTable().put(varName, type);
            LOG.trace("TypeTable now contains "+typeTable());
        }
    }

    private void throwAlreadyUsedException(String varName){ throw new CompilationException("Variable " + varName + " with the same name exist."); }

    /**
     * Get the type of a variable
     * @param varName the variable name
     * @return the type of the variable
     */
    public Class getType(String varName) {
        LOG.trace("TypeTable contains "+typeTable() + " in "+System.identityHashCode(typeTable()));
        if(typeTable().containsKey(varName)){
            LOG.trace("Found variable "+varName +" as "+typeTable().get(varName).getSimpleName());
            return typeTable().get(varName);
        }else{
            throw new CompilationException("Undefined variable: "+varName);
        }
    }

    /**
     *
     * @return
     */
    private Map<String, ArrayList<Integer>> arraySizeTable() { return sizeOfArray; }

    /**
     *
     * @return
     */
    private int current() { return current; }

    /**
     *
     * @param cur
     */
    private void current(int cur) { current = cur; }

    /**
     *
     * @return
     */
    private Map<String, Integer> symbolTable() { return symbolTable; }

    /**
     *
     * @return
     */
    private Map<String, Class> typeTable() { return typeTable; }


    /**
     * Compare object
     * @param o
     * @return
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Scope)) return false;
        Scope scope = (Scope) o;
        return current() == scope.current() &&
                Objects.equals(symbolTable(), scope.symbolTable()) &&
                Objects.equals(typeTable(), scope.typeTable()) &&
                Objects.equals(arraySizeTable(), scope.arraySizeTable());
    }

    /**
     * generate hashCode
     * @return
     */
    @Override
    public int hashCode() {
        return Objects.hash(current(), symbolTable(),typeTable(), arraySizeTable());
    }


    public int numberOfParams(){
        return funcnumberOfParameters;
    }

    public void numberOfParams(int nbrParameters){
        funcnumberOfParameters = nbrParameters;
    }

    public int callFuncNumberOfparams(){
        return callFuncNumberOfparameters;
    }

    public void callFuncNumberOfparams(int callFuncNumberOfparams){
        callFuncNumberOfparameters = callFuncNumberOfparams;
    }
}
