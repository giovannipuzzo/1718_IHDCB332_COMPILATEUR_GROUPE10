package models;

import java.util.HashMap;
import java.util.Map;

public class Global extends Scope{
    private String current;
    private Map<String, Scope> Scopes;
    private Map<String,Class> funcs;

    public Global() {
        super();
        this.current = null ;
        this.Scopes = new HashMap<>();
        this.funcs = new HashMap<>();
    }
}
