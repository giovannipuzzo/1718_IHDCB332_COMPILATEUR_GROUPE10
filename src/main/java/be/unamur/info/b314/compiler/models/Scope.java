package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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

    public void putType(String varName, Class type) {
        if(this.typeTable.containsKey(varName)){
            throwAlreadyUsedException(varName);
        }else{
            typeTable.put(varName, type);
        }
    }


    public Class getType(String varName){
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
