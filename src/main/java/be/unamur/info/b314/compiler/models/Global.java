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


    /**
     * Creates an empty Global scope
     */
    public Global() {
        super();
        this.current = null ;
        this.function_scopes = new HashMap<>();
        this.function_names = new HashMap<>();
    }

    @Override
    public boolean isDefined(String varName) {
        if(isInFunction()){
            if(Current().isDefined(varName)){
                LOG.trace(varName+ " defined in function.");
                return Current().isDefined(varName);
            }else{
                LOG.trace(varName+ " not defined in function, asking global.");
                return super.isDefined(varName);
            }
        }
        return super.isDefined(varName);
    }

    @Override
    public ArrayList<Integer> getSizeOfArray(String varName) {
        if(isInFunction() && Current().isDefined(varName)){
            return Current().getSizeOfArray(varName);
        }
        return super.getSizeOfArray(varName);
    }

    @Override
    public boolean isArray(String name) {
        if(isInFunction() && Current().isDefined(name)){
            return Current().isArray(name);
        }
        return super.isArray(name);
    }

    @Override
    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        if(isInFunction()){
            Current().putArray(varName, type, size);
        }else{
            super.putArray(varName, type, size);
        }
    }

    @Override
    public void putType(String varName, Class type) {
        if(isInFunction()){
            LOG.trace("Saving "+varName+" in function scope");
            Current().putType(varName, type);
        }else {
            LOG.trace("Saving "+varName+" in global scope");
            super.putType(varName, type);
        }
    }

    @Override
    public Class getType(String varName) {
        if(isInFunction() && Current().isDefined(varName)){
            return Current().getType(varName);
        }
        return super.getType(varName);
    }

    /**
     * Register a function with a name and a type.
     * @param name The function name (identifier)
     * @param type The function type
     * @throws CompilationException when a function with the same name has already been declared.
     */
    public void declareFunction(String name, Class type){
        if(getFunction_names().containsKey(name)){
            throw new CompilationException("The function with name "+name+" already exists!");
        }
        if(this.isDefined(name)){
            throw new CompilationException("The name "+name+" is already used!");
        }

            putFunct(name, type);
            putScope(name, new Scope());

    }

    private void putFunct(String name, Class type) {
        if(!getFunction_names().containsKey(name)){
            getFunction_names().put(name, type);
        }else{
            throw new CompilationException("A function with name "+name+" has already been declared.");
        }
    }

    private void putScope(String name, Scope scope) {
        if(!getFunction_scopes().containsKey(name)){
            getFunction_scopes().put(name, scope);
            scope.putVar(name);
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
        if(getFunction_names().containsKey(name)){
            LOG.trace("Found type of function "+name+  " as "+ getFunction_names().get(name).getSimpleName());
            return getFunction_names().get(name);
        }else{
            throw new CompilationException("Function "+name+" hasn't been declared.");
        }
}

    /**
     * Get the scope of a function
     * @param name the name of the function
     * @return the scope of the function
     */
    private Scope getFunctionScope(String name){
        if(!getFunction_names().containsKey(name)){
            throw new CompilationException("Function "+name+" is not defined.");
        }
        if(!getFunction_scopes().containsKey(name)){
            throw new CompilationException("No scope defined for function "+name);
        }
        return getFunction_scopes().get(name);
}

    /**
     * Check if currently analyzing a function
     * @return true if in function, false if not
     */
    private boolean isInFunction() {
        return ! (Current()==null);
    }

    public void startFunction(String functionName) {
       setCurrent(getFunctionScope(functionName));
    }

    public void endFunction(){
        if(Current() == null){
            throw new CompilationException("End of function while not in function");
        }
        setCurrent(null);
    }

    private Map<String, Scope> getScopesTable() {
        return function_scopes;
    }

    private Map<String, Class> getFuncsTable() {
        return function_names;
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

    public Map<String, Scope> getFunction_scopes() {
        return function_scopes;
    }

    public void setFunction_scopes(Map<String, Scope> function_scopes) {
        this.function_scopes = function_scopes;
    }

    public Map<String, Class> getFunction_names() {
        return function_names;
    }

    public void setFunction_names(Map<String, Class> function_names) {
        this.function_names = function_names;
    }

    public Scope Current() {
        return this.current;
    }

    public void setCurrent(Scope current) {
        this.current = current;
    }

}
