package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Contrainte portant sur une seule variable.
 * Une valeur est autorisée si elle appartient à un ensemble donné.
 */
public class UnaryConstraint implements Constraint {

    private Variable variable;
    private Set<Object> allowedValues;
    private Set<Variable> scope;

    /**
     * Construit une contrainte unaire.
     *
     * @param variable      la variable concernée
     * @param allowedValues l'ensemble des valeurs autorisées
     */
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

    /**
     * Vérifie que la valeur affectée à la variable est autorisée.
     *
     * @param assignment l'affectation
     * @return true si la valeur est dans l'ensemble autorisé
     * @throws IllegalArgumentException si la variable n'est pas instanciée
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (!assignment.containsKey(variable)) {
            throw new IllegalArgumentException("Variable non instanciée");
        }
        return allowedValues.contains(assignment.get(variable));
    }
    @Override
    public String toString() {
        return variable + " ∈ " + allowedValues;
    }
}