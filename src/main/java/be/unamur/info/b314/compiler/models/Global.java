package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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

    public String getGlobalCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public Map<String, Scope> getScopes() {
        return scopes;
    }

    public void setScopes(Map<String, Scope> scopes) {
        this.scopes = scopes;
    }

    public Map<String, Class> getFuncs() {
        return funcs;
    }

    public void setFuncs(Map<String, Class> funcs) {
        this.funcs = funcs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Global)) return false;
        if (!super.equals(o)) return false;
        Global global = (Global) o;
        return Objects.equals(getCurrent(), global.getCurrent()) &&
                Objects.equals(getScopes(), global.getScopes()) &&
                Objects.equals(getFuncs(), global.getFuncs());
    }

    @Override
    public int hashCode() {

        return Objects.hash(super.hashCode(), getCurrent(), getScopes(), getFuncs());
    }

}
