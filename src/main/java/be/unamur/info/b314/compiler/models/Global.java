package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 *
 * Root of all the scopes
 */
public class Global extends Scope{
    private Scope current;
    private Map<String, Scope> function_scopes;
    private Map<String,Class> function_names;
    private static final Logger LOG = LoggerFactory.getLogger(Global.class);

    @Override
    public boolean isDefined(String varName) {
        if(isInFunction()){
            if(current.isDefined(varName)){
                LOG.trace(varName+ " defined in function.");
                return current.isDefined(varName);
            }else{
                LOG.trace(varName+ " not defined in function, asking global.");
                return super.isDefined(varName);
            }
        }
        return super.isDefined(varName);
    }

    @Override
    public ArrayList<Integer> getSizeOfArray(String varName) {
        if(isInFunction() && current.isDefined(varName)){
            return current.getSizeOfArray(varName);
        }
        return super.getSizeOfArray(varName);
    }

    @Override
    public boolean isArray(String name) {
        if(isInFunction() && current.isDefined(name)){
            return current.isArray(name);
        }
        return super.isArray(name);
    }

    @Override
    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        if(isInFunction()){
            current.putArray(varName, type, size);
        }else{
            super.putArray(varName, type, size);
        }
    }

    @Override
    public void putType(String varName, Class type) {
        if(isInFunction()){
            LOG.trace("Saving "+varName+" in function scope");
            current.putType(varName, type);
        }else {
            LOG.trace("Saving "+varName+" in global scope");
            super.putType(varName, type);
        }
    }

    @Override
    public Class getType(String varName) {
        if(isInFunction() && isDefined(varName)){
            try{
            return current.getType(varName);
            }catch (CompilationException e){LOG.trace("Wasn't in function scope.");}
        }
        return super.getType(varName);
    }

    /**
     * Creates an empty Global scope
     */
    public Global() {
        super();
        this.current = null ;
        this.function_scopes = new HashMap<>();
        this.function_names = new HashMap<>();
    }

    /**
     * Register a function with a name and a type.
     * @param name The function name (identifier)
     * @param type The function type
     * @throws CompilationException when a function with the same name has already been declared.
     */
    public void declareFunction(String name, Class type){
        if(function_names.containsKey(name)){
            throw new CompilationException("The function with name "+name+" already exists!");
        }
        if(this.isDefined(name)){
            throw new CompilationException("The name "+name+" is already used!");
        }

            putFunct(name, type);
            putScope(name, new Scope());
            getFunctionScope(name).putType(name, TypeForB314.NOTHING.getForB314()); // The scope of the function knows himself, but stored as void so it cannot be assigned nor used

    }

    private void putFunct(String name, Class type) {
        if(!function_names.containsKey(name)){
            function_names.put(name, type);
        }else{
            throw new CompilationException("A function with name "+name+" has already been declared.");
        }
    }

    private void putScope(String name, Scope scope) {
        if(!function_scopes.containsKey(name)){
            function_scopes.put(name, scope);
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
        if(function_names.containsKey(name)){
            LOG.trace("Found type of function "+name+  " as "+ function_names.get(name).getSimpleName());
            return function_names.get(name);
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
        if(!function_names.containsKey(name)){
            throw new CompilationException("Function "+name+" is not defined.");
        }
        if(!function_scopes.containsKey(name)){
            throw new CompilationException("No scope defined for function "+name);
        }
        return function_scopes.get(name);
}

    /**
     * Check if currently analyzing a function
     * @return true if in function, false if not
     */
    public boolean isInFunction() {
        return ! (current==null);
    }

    public void startFunction(String functionName) {
        this.current = getFunctionScope(functionName);
    }

    public void endFunction(){
        if(current == null){
            throw new CompilationException("End of function while not in function");
        }
        current = null;
    }

    private Map<String, Scope> getScopesTable() {
        return function_scopes;
    }

    public void setScopesTable(Map<String, Scope> scopes) {
        this.function_scopes = scopes;
    }

    private Map<String, Class> getFuncsTable() {
        return function_names;
    }

    public void setFuncsTable(Map<String, Class> funcs) {
        this.function_names = funcs;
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
