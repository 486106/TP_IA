package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Implication implements Constraint {

    private Variable v1;
    private Variable v2;
    private Set<Object> s1;
    private Set<Object> s2;
    private Set<Variable> scope;

    public Implication(Variable v1, Set<Object> s1, Variable v2, Set<Object> s2) {
        this.v1 = v1;
        this.s1 = s1;
        this.v2 = v2;
        this.s2 = s2;
        this.scope = new HashSet<>();
        this.scope.add(v1);
        this.scope.add(v2);
    }

    @Override
    public Set<Variable> getScope() {
        return this.scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (!assignment.containsKey(v1) || !assignment.containsKey(v2)) {
            throw new IllegalArgumentException("Variables non instanciées");
        }

        Object value1 = assignment.get(v1);
        Object value2 = assignment.get(v2);

        // Si v1 n'est pas dans s1, l'implication est vraie (cas "faux ⇒ X" = vrai)
        if (!s1.contains(value1)) {
            return true;
        }

        // Sinon, v2 doit être dans s2
        return s2.contains(value2);
    }
}