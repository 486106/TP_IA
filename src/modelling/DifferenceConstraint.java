package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DifferenceConstraint implements Constraint {

    private Variable v1;
    private Variable v2;
    private Set<Variable> scope;

    public DifferenceConstraint(Variable v1, Variable v2) {
        this.v1 = v1;
        this.v2 = v2;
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
        return !assignment.get(v1).equals(assignment.get(v2));
    }
}