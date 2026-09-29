package modelling;

import java.util.*;

public class Variable {
    private String name;
    private Set<Object> domain;

    public Variable(String name, Set<Object> domain) {
        this.name = name;
        this.domain = new HashSet<>(domain);
    }

    public String getName() {
        return name;
    }

    public Set<Object> getDomain() {
        return domain;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Variable)) {
            return false;
        }

        Variable other = (Variable) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}