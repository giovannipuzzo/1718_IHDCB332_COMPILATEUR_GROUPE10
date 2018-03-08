package be.unamur.info.b314.compiler.utilities;

import be.unamur.info.b314.compiler.models.Pushable;

public class Operator extends Pushable{
private String value;

public Operator(String value){
    super();
    this.value = value;
}

public String getValue(){
    return value;
}

    @Override
    public String toString() {
        return value;
    }
}
