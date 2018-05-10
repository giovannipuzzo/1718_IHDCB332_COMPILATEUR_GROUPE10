package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Represents a context
 */
public class Scope {
    private int current;
    private int sign_index;
    private static final Logger LOG = LoggerFactory.getLogger(Scope.class);
    private final Map<String,Integer> symbolTable;
    private Map<Integer, TypeForB314> signature;
    private Map<String,Class> typeTable;
    private Map<String,ArrayList<Integer>>  sizeOfArray;
    private final int PARAMETERS_OFFSET = 99;

    /**
     * Create an empty scope
     */
    Scope(){
        this.symbolTable = new TreeMap<>();
        this.typeTable = new TreeMap<>();
        this.sizeOfArray = new TreeMap<>();
        this.signature = new TreeMap<>();
        this.current = 0;
        this.sign_index = 0;
    }

    Map<String,Integer> getSymbolTable(){
        return symbolTable;
    }

    Map<String, Class> getTypeTable(){
        return typeTable;
    }

    int getSignatureSize(){
        return signature.size();
    }

    int getNumberOfArray(){
        return sizeOfArray.size();
    }

    public int getPARAMETERS_OFFSET(){
        return PARAMETERS_OFFSET;
    }

    /**
     * Assign a number to a symbol and put it in the symbol table
     * @param varName the name of the variable to store in the symbol table (with a number)
     */
     void putVar(String varName) {
        if(symbolTable.containsKey(varName)) {
            throwAlreadyUsedException(varName);
        }
        else {
            LOG.trace("register offset of "+current+" for "+varName);
            symbolTable.put(varName, current);
            current = current+ 1;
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
    public boolean isDefined(String varName){
        LOG.trace("Scope contains: "+symbolTable);
        return (varName != null && !varName.isEmpty() && (symbolTable.containsKey(varName) || typeTable.containsKey(varName)));
    }
    /**
     * Register an array with a name, a type and a size.
      * @param varName the name of the array to register
     * @param type the type of the array to register
     * @param size an ArrayList of Integer containing each size of each dimension
     * @throws CompilationException when the array size is not between 1 and 2 and if the name has already been registered
     */
    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        if(typeTable.containsKey(varName)){
            throwAlreadyUsedException(varName);
        }else{
            typeTable.put(varName, type);
            LOG.trace("TypeTable now contains "+typeTable);
        }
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
     * Returns the number of variables declared in this scope
     * @return the size of the symbol table as integer.
     */
 public int getSymbolTableSize(){
        LOG.trace("Scope contains: "+symbolTable);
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


    @Override
    public int hashCode() {
        return Objects.hash(current, symbolTable, typeTable, sizeOfArray);
    }

    /**
     * Register a parameter for a function (in order)
     * @param visit the type of the parameter that will be registered as a next element of the sequence of parameters
     */
    public void addSignature(TypeForB314 visit) {
     signature.put( sign_index,visit);
     sign_index++;
    }

    /**
     * Check if a given parameter type for a given index is part of the signature of the function
     * @param visit the type of the parameter
     * @param i the position in the signature of the function
     * @return true if the type match, false if it doesn't
     */
    public boolean isValidParameter(TypeForB314 visit, int i) {
        LOG.trace("Let's check if "+visit+" at position "+i+" is in function signature...");
        LOG.trace(signature.toString());
     return signature.get(i).equals(visit);
    }
}
