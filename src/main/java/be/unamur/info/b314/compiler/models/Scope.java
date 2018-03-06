package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a context
 */
public class Scope {
    private int current;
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

    public void putVar(String varName) {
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

    public Map<String, Integer> getSymbolTable() {
        return symbolTable;
    }

    private Map<String, Class> getTypeTable() {
        return typeTable;
    }

    private void setTypeTable(Map<String, Class> typeTable) {
        this.typeTable = typeTable;
    }

    public Map<String, ArrayList<Integer>> getSizeOfArray() {
        return sizeOfArray;
    }

    public void setSizeOfArray(Map<String, ArrayList<Integer>> sizeOfArray) {
        this.sizeOfArray = sizeOfArray;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Scope)) return false;
        Scope scope = (Scope) o;
        return getCurrent() == scope.getCurrent() &&
                Objects.equals(getSymbolTable(), scope.getSymbolTable()) &&
                Objects.equals(getTypeTable(), scope.getTypeTable()) &&
                Objects.equals(getSizeOfArray(), scope.getSizeOfArray());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCurrent(), getSymbolTable(), getTypeTable(), getSizeOfArray());
    }

    public void putType(String varName, Class type) {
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
}
