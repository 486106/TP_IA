package modelling;

import java.util.HashSet;
import java.util.Set;

public class BooleanVariable extends Variable {

    public BooleanVariable(String name) {
        super(name, createDomain());
    }

  
    private static Set<Object> createDomain() {
        Set<Object> domain = new HashSet<>();
        domain.add(true);
        domain.add(false);
        return domain;
    }
}