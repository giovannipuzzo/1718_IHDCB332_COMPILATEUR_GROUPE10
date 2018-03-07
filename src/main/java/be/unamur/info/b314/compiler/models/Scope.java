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

    public Scope(){
        this(0);
    }

    public Scope(int current){
        this.symbolTable = new HashMap<>();
        this.typeTable = new HashMap<>();
        this.sizeOfArray = new HashMap<>();
        this.current = current;
    }

    private void putVar(String varName) {
        if(this.symbolTable.containsKey(varName)) {
            throwAlreadyUsedException(varName);
        }
        else {
            this.symbolTable.put(varName, current);
            current++;
        }
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    private Map<String, Integer> getSymbolTable() {
        return symbolTable;
    }

    private Map<String, Class> getTypeTable() {
        return typeTable;
    }

    private void setTypeTable(Map<String, Class> typeTable) {
        this.typeTable = typeTable;
    }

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

    private Map<String, ArrayList<Integer>> getArraySizeTable() {
        return sizeOfArray;
    }

    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        putType(varName, type);
        if(size==null || size.size() > 2 || size.size() < 1){
            throw new CompilationException("Array size dimension not 1 or 2.");
        }else{
            sizeOfArray.put(varName, size);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Scope)) return false;
        Scope scope = (Scope) o;
        return getCurrent() == scope.getCurrent() &&
                Objects.equals(this.getSymbolTable(), scope.getSymbolTable()) &&
                Objects.equals(this.getTypeTable(), scope.getTypeTable()) &&
                Objects.equals(this.getArraySizeTable(), scope.getArraySizeTable());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCurrent(), getSymbolTable(), getTypeTable(), getArraySizeTable());
    }

    public void putType(String varName, Class type) {
        LOG.trace("Saving "+varName+" as "+type.getTypeName());
        putVar(varName);
        if(this.typeTable.containsKey(varName)){
            throwAlreadyUsedException(varName);
        }else{
            typeTable.put(varName, type);
        }
    }


    public Class getTypeTable(String varName){
        if(typeTable.containsKey(varName)){
            return typeTable.get(varName);
        }else{
            throw new CompilationException("Variable "+varName +" is not declared!");
        }
    }

    private void throwAlreadyUsedException(String varName){
        throw new CompilationException("Variable " + varName + " with the same name exist.");
    }

    public Class getType(String s) {
        if(typeTable.containsKey(s)){
            LOG.trace("Found variable "+s +" as "+typeTable.get(s).getSimpleName());
            return typeTable.get(s);
        }else{
            throw new CompilationException("Undefined variable: "+s);
        }
    }
}
