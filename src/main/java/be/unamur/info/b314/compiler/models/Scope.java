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

}
