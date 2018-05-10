package be.unamur.info.b314.compiler.models;

import be.unamur.info.b314.compiler.exception.CompilationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 *
 * Root of all the scopes
 */
public class Global extends Scope{
    private boolean function;
    private Scope current;
    private Map<String, Scope> function_scopes;
    private Map<String,Class> function_names;
    private static final Logger LOG = LoggerFactory.getLogger(Global.class);


    public boolean isFunction(String name){
        return function_scopes.containsKey(name);
    }

    /**
     * Creates an empty Global scope
     */
    public Global() {
        super();
        this.function=false;
        this.current = null ;
        this.function_scopes = new TreeMap<>();
        this.function_names = new TreeMap<>();
    }

    @Override
    public boolean isDefined(String varName) {
        if(isInSubScope()){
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
        if(isInSubScope() && current.isDefined(varName)){
            return current.getSizeOfArray(varName);
        }
        return super.getSizeOfArray(varName);
    }

    @Override
    public boolean isArray(String name) {
        if(isInSubScope() && current.isDefined(name)){
            return current.isArray(name);
        }
        return super.isArray(name);
    }

    @Override
    public void putArray(String varName, Class type, ArrayList<Integer> size) {
        if(isInSubScope()){
            current.putArray(varName, type, size);
        }else{
            super.putArray(varName, type, size);
        }
    }

    @Override
    public void putType(String varName, Class type) {
        if(isInSubScope()){
            LOG.trace("Saving "+varName+" in function scope");
            current.putType(varName, type);
        }else {
            LOG.trace("Saving "+varName+" in global scope");
            super.putType(varName, type);
        }
    }

    @Override
    public Class getType(String varName) {
        if(isInSubScope() && current.isDefined(varName)){
            LOG.trace(varName+" is defined locally");
            return current.getType(varName);
        }
        LOG.trace(varName+" was not defined locally. Check at global...");
        return super.getType(varName);
    }

    /**
     * Register a function with a name and a type.
     * @param name The function name (identifier)
     * @param type The function type
     * @throws CompilationException when a function with the same name has already been declared.
     */
    public void declareFunction(String name, Class type){
        if(function_Names().containsKey(name)){
            throw new CompilationException("The function with name "+name+" already exists!");
        }
        if(this.isDefined(name)){
            throw new CompilationException("The name "+name+" is already used!");
        }

            putFunct(name, type);
            putScope(name, new Scope());

    }


    private void putFunct(String name, Class type) {
        if(!function_Names().containsKey(name)){
            function_Names().put(name, type);
        }else{
            throw new CompilationException("A function with name "+name+" has already been declared.");
        }
    }

    private void putScope(String name, Scope scope) {
        if(!functionScopes().containsKey(name)){
            functionScopes().put(name, scope);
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
        if(function_Names().containsKey(name)){
            LOG.trace("Found type of function "+name+  " as "+ function_Names().get(name).getSimpleName());
            return function_Names().get(name);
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
        if(!function_Names().containsKey(name)){
            throw new CompilationException("Function "+name+" is not defined.");
        }
        if(!functionScopes().containsKey(name)){
            throw new CompilationException("No scope defined for function "+name);
        }
        return functionScopes().get(name);
}

    /**
     * Check if currently analyzing a function
     * @return true if in function, false if not
     */
    private boolean isInSubScope() {
        return ! (current==null);
    }

    public void startFunction(String functionName) {
        current = getFunctionScope(functionName);
    }

    public void endFunction(){
        if(current == null){
            throw new CompilationException("End of function while not in function");
        }
        current = null;
    }

    public void startWhen(String name){
        //TODO know if we must check if two when MUST be different
        LOG.trace("Declaring when as "+name);
        Scope s = new Scope();
        current = s;
        putScope(name, s);
    }
    public void endWhen(){
        if(current== null){
            throw new CompilationException("End of when while not in when");
        }
        LOG.trace("End when");
        current = null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Global)) return false;
        if (!super.equals(o)) return false;
        Global global = (Global) o;
        return Objects.equals(current, global.current) &&
                Objects.equals(function_scopes, global.function_scopes) &&
                Objects.equals(function_names, global.function_names);
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), current, function_scopes, function_names); }

    private Map<String, Scope> functionScopes() { return function_scopes; }


    private Map<String, Class> function_Names() { return function_names; }

    public boolean isInFunction(){
        return function;
    }

    public void loadFunctionScope(String name){
        function=true;
        LOG.trace("PCODE Loading scope of "+name);
        loadWhenScope(name);
        if(!function_names.containsKey(name)){
            throw new CompilationException("PCODE generation failed: "+name+" : not a function (when)");
        }
    }


    public void unloadFunctionScope(String name){
        function=false;
        unloadWhenScope(name);
    }

    @Override
    public int getSymbolTableSize() {
        if(isInSubScope()){
            return  super.getSymbolTableSize()+current.getSymbolTableSize()-1+getPARAMETERS_OFFSET();
        }else{
            return super.getSymbolTableSize()+getPARAMETERS_OFFSET();
        }
    }

    public int getFunctionParametersNumber(String fctName){
        return function_scopes.get(fctName).getSignatureSize();
    }

    private int getFunctionParametersNumber(){
        return current.getSignatureSize();
    }

    @Override
    public int getOffset(String var) {
        if(isInSubScope() && current.isDefined(var)) {
            if(function) {
                LOG.trace("In FUNCTION subscope : " + current.getOffset(var));
                return super.getSymbolTableSize()+current.getOffset(var)+4;
            }else{
                LOG.trace("In subscope : " + current.getOffset(var) + " + " + super.getSymbolTableSize());
                return current.getOffset(var) + super.getSymbolTableSize() - 1 + getPARAMETERS_OFFSET();
            }
        }else{
            if(function){
                LOG.trace("In FUNCTION subscope: GLOBAL: "+super.getOffset(var));
                return super.getOffset(var)+5;
            }else{
                return super.getOffset(var)+getPARAMETERS_OFFSET();
            }
        }
    }

    public void loadWhenScope(String name){
        LOG.trace("Loading scope of "+name);
        if(function_scopes.containsKey(name)){
            current = function_scopes.get(name);
        }else{
            throw new CompilationException("PCODE generation failed: "+name+" : no such context");
        }
    }

    public void unloadWhenScope(String name){
        LOG.trace("Unloading scope of "+name);
        if(current != null) {
            current = null;
        }else{
            throw new CompilationException("PCODE generation failed: "+name+" : cannot discharge when not in scope");
        }
    }

    /**
     * Indicate if a variable is global from the context in which it is called
     * @param varName the variable to check
     * @return true if the variable is global, false if not
     */
    public boolean isGlobal(String varName){
        if(isInSubScope() && current.isDefined(varName)){
            return false;
        }else{
            return super.isDefined(varName);
        }
    }

    public void addSignature(TypeForB314 visit) {
        if(visit == null){
            throw new CompilationException("Cannot register signature for null");
        }
        if(!isInSubScope()){
            throw new CompilationException("Cannot register signature while not in function.");
        }
        current.addSignature(visit);
    }

    public Map<String, Class> getGlobals(){
        return getTypeTable();
    }

    public void validFunctionParameter(TypeForB314 visit, int i, String id) {
        if(!function_scopes.containsKey(id)){
            throw new CompilationException("Invalid function "+id);
        }
        if(!function_scopes.get(id).isValidParameter(visit, i)){
            throw new CompilationException("Invalid parameter for function "+id +" ["+visit+"] is not part of its signature.");
        }
    }

    public int getGlobalSymbolTableSize() {
        return super.getSymbolTableSize();
    }

    public boolean isGlobalArray(String s) {
        return super.isArray(s);
    }

    public Map<String, Integer> getGlobalOffsets(){
        return super.getSymbolTable();
    }

    public int getNumberOfFunctions() {
        return function_scopes.size();
    }

    public int getGlobalNumberOfArray() {
        return super.getNumberOfArray();
    }
}
