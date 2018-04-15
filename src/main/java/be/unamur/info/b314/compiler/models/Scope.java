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
        if(symbolTable.containsKey(varName)) {
            throwAlreadyUsedException(varName);
        }
        else {
            symbolTable.put(varName, current());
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
        if(!typeTable.containsKey(varName)){
            throw new CompilationException("Array "+varName+" has not been declared.");
        }
        if(!sizeOfArray.containsKey(varName)) {
            throw new CompilationException("Array "+varName+ " doesn't have a size.");
        }else{
            return sizeOfArray.get(varName);
        }
    }
    /**
     * Check if a variable is an array
     * @param name the name of the variable to check
     * @return true if array, false if not
     */
    public boolean isArray(String name){ return ((name != null && !name.isEmpty()) && sizeOfArray.containsKey(name)); }
    /**
     * Check if a symbol is defined
     * @param varName the symbol to research
     * @return true if the symbol exists, false if not
     */
    public boolean isDefined(String varName){ return (varName != null && !varName.isEmpty() && symbolTable.containsKey(varName)); }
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
            sizeOfArray.put(varName, size);
            if(size.size() == 1){
                for(int i=0;i<size.get(0);i++){
                    putVar(varName+"_"+i);
                }
            }else if(size.size() == 2){

                for(int i=0;i<size.get(0);i++){
                    for(int j=0;j<size.get(1);j++){
                        putVar(varName+"_"+i+"_"+j);
                    }
                }
            }
            else{
                throw new CompilationException("Bad size for array!");
            }
        }
    }
    /**
     * Register a variable with a type
     * @param varName the name of the variable
     * @param type the type of the variable
     * @throws CompilationException if the name of the variable has already been registered
     */
    public void putType(String varName, Class type) {
        LOG.trace("Saving "+varName+" as "+type.getTypeName() + " in "+System.identityHashCode(typeTable));
        putVar(varName);
        if(typeTable.containsKey(varName)){
            throwAlreadyUsedException(varName);
        }else{
            typeTable.put(varName, type);
            LOG.trace("TypeTable now contains "+typeTable);
        }
    }

    private void throwAlreadyUsedException(String varName){ throw new CompilationException("Variable " + varName + " with the same name exist."); }

    /**
     * Get the type of a variable
     * @param varName the variable name
     * @return the type of the variable
     */
    public Class getType(String varName) {
        LOG.trace("TypeTable contains "+typeTable + " in "+System.identityHashCode(typeTable));
        if(typeTable.containsKey(varName)){
            LOG.trace("Found variable "+varName +" as "+typeTable.get(varName).getSimpleName());
            return typeTable.get(varName);
        }else{
            throw new CompilationException("Undefined variable: "+varName);
        }
    }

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

 public int getSymbolTableSize(){
        return symbolTable.size();
 }

    /**
     * Returns the position of the declaration as integer (the offset).
     * @param var the name of the variable
     * @return the position of the offset
     */
 public int getOffset(String var){
     return symbolTable.get(var);
 }


    /**
     * generate hashCode
     * @return
     */
    @Override
    public int hashCode() {
        return Objects.hash(current(), symbolTable, typeTable, sizeOfArray);
    }

}
