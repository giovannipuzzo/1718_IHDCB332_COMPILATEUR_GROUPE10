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
    private Map<String,Class> type;
    private Map<String,ArrayList<Integer>>  sizeOfArray;

    public Scope(){
        this.symbolTable = new HashMap<>();
        this.type = new HashMap<>();
        this.sizeOfArray = new HashMap<>();
        current = 0;
    }

    public void putVar(String varName) {
        if(this.symbolTable.containsKey(varName)) {
            throw new CompilationException("Variable " + varName + " with the same name exist.");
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

    public Map<String, Class> getType() {
        return type;
    }

    public void setType(Map<String, Class> type) {
        this.type = type;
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
                Objects.equals(getType(), scope.getType()) &&
                Objects.equals(getSizeOfArray(), scope.getSizeOfArray());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCurrent(), getSymbolTable(), getType(), getSizeOfArray());
    }

}
