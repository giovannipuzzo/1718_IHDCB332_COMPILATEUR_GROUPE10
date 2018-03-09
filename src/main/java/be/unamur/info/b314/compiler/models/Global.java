package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    private static final Logger LOG = LoggerFactory.getLogger(Global.class);

    /**
     * Creates an empty Global scope
     */
    public Global() {
        super();
        this.current = null ;
        this.scopes = new HashMap<>();
        this.funcs = new HashMap<>();
    }

    /**
     * Register a function with a name and a type.
     * @param name The function name (identifier)
     * @param type The function type
     * @throws CompilationException when a function with the same name has already been declared.
     */
    public void declareFunction(String name, Class type){
        if(funcs.containsKey(name)){
            throw new CompilationException("The function with name "+name+" already exists!");
        }
        if(this.isDefined(name)){
            throw new CompilationException("The name "+name+" is already used!");
        }

            putFunct(name, type);
            putScope(name, new Scope());
            getFunctionScope(name).putType(name, type); // The scope of the function knows himself

    }

    private void putFunct(String name, Class type) {
        if(!funcs.containsKey(name)){
            funcs.put(name, type);
        }else{
            throw new CompilationException("A function with name "+name+" has already been declared.");
        }
    }

    private void putScope(String name, Scope scope) {
        if(!scopes.containsKey(name)){
            scopes.put(name, scope);
        }else{
            throw new CompilationException("A scope with name "+name+" has already been declared.");
        }
    }

    /**
     * Research the type of a given function.
     * @param name The function name
     * @return the function type
     * @throws CompilationException when the function hasn't been declared
     */
    public Class getFuncType(String name){
        if(funcs.containsKey(name)){
            LOG.trace("Found type of function "+name+  " as "+funcs.get(name).getSimpleName());
            return funcs.get(name);
        }else{
            throw new CompilationException("Function "+name+" hasn't been declared.");
        }
}

    /**
     * Get the scope of a function
     * @param name the name of the function
     * @return the scope of the function
     */
    public Scope getFunctionScope(String name){
        if(!funcs.containsKey(name)){
            throw new CompilationException("Function "+name+" is not defined.");
        }
        if(!scopes.containsKey(name)){
            throw new CompilationException("No scope defined for function "+name);
        }
        return scopes.get(name);
}

    public String getGlobalCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    private Map<String, Scope> getScopesTable() {
        return scopes;
    }

    public void setScopesTable(Map<String, Scope> scopes) {
        this.scopes = scopes;
    }

    private Map<String, Class> getFuncsTable() {
        return funcs;
    }

    public void setFuncsTable(Map<String, Class> funcs) {
        this.funcs = funcs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Global)) return false;
        if (!super.equals(o)) return false;
        Global global = (Global) o;
        return Objects.equals(getCurrent(), global.getCurrent()) &&
                Objects.equals(getScopesTable(), global.getScopesTable()) &&
                Objects.equals(getFuncsTable(), global.getFuncsTable());
    }

    @Override
    public int hashCode() {

        return Objects.hash(super.hashCode(), getCurrent(), getScopesTable(), getFuncsTable());
    }

}
