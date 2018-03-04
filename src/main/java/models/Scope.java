package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import Exception.CompilationException;

/**
 * Represents a context
 */
public class Scope {
    private final Map<String,Integer> symbolTable;
    private Map<String,Class> type;
    private Map<String,ArrayList<Integer>>  SizeOfArray;

    public Scope(){
        this.symbolTable = new HashMap<>();
        this.type = new HashMap<>();
        this.SizeOfArray = new HashMap<>();
    }

    public void ExistVar(String var) {
        if(this.symbolTable.containsKey(var))
            throw new CompilationException("Variable " + var + " with the same name exist");
        else this.symbolTable.put(var,0);
    }

}
