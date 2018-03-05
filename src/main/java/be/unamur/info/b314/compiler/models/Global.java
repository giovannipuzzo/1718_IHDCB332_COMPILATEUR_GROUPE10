package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * Root of all the scopes
 */
public class Global extends Scope{
    private String current;
    private Map<String, Scope> scopes;
    private Map<String,Class> funcs;

    public Global() {
        super();
        this.current = null ;
        this.scopes = new HashMap<>();
        this.funcs = new HashMap<>();
    }

    public void declareFunction(String name){
        if(scopes.containsKey(name)){
            throw new CompilationException("The function with name "+name+" already exists!");
        }else{
            scopes.put(name, new Scope());
        }
    }

}
