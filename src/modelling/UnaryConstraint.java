package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class UnaryConstraint implements Constraint {

    private Variable variable;
    private Set<Object> allowedValues;
    private Set<Variable> scope;

    public UnaryConstraint(Variable variable, Set<Object> allowedValues) {
        this.variable = variable;
        this.allowedValues = allowedValues;
        this.scope = new HashSet<>();
        this.scope.add(variable);
    }

    @Override
    public Set<Variable> getScope() {
        return this.scope;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (!assignment.containsKey(variable)) {
            throw new IllegalArgumentException("Variable non instanciée");
        }
        return allowedValues.contains(assignment.get(variable));
    }
}