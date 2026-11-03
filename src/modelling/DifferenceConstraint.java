package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Contrainte binaire imposant que deux variables aient des valeurs différentes.
 */
public class DifferenceConstraint implements Constraint {

    private Variable v1;
    private Variable v2;
    private Set<Variable> scope;

    /**
     * Construit une contrainte de différence entre deux variables.
     *
     * @param v1 première variable
     * @param v2 deuxième variable
     */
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

    /**
     * Vérifie que les valeurs des deux variables sont différentes.
     *
     * @param assignment l'affectation
     * @return true si v1 ≠ v2
     * @throws IllegalArgumentException si une des variables n'est pas instanciée
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (!assignment.containsKey(v1) || !assignment.containsKey(v2)) {
            throw new IllegalArgumentException("Variables non instanciées");
        }
        return !assignment.get(v1).equals(assignment.get(v2));
    }

    @Override
    public String toString() {
        return v1 + " ≠ " + v2;
    }
}