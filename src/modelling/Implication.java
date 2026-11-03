package modelling;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Contrainte conditionnelle : SI (v1 ∈ s1) ALORS (v2 ∈ s2).
 * Si v1 n'est pas dans s1, l'implication est toujours vraie.
 */
public class Implication implements Constraint {

    private Variable v1;
    private Variable v2;
    private Set<Object> s1;
    private Set<Object> s2;
    private Set<Variable> scope;

    /**
     * Construit une implication.
     *
     * @param v1 première variable
     * @param s1 ensemble de valeurs déclenchant l'implication
     * @param v2 deuxième variable
     * @param s2 ensemble de valeurs imposé si l'implication est déclenchée
     */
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

    /**
     * Vérifie l'implication.
     *
     * @param assignment l'affectation
     * @return true si l'implication est satisfaite
     * @throws IllegalArgumentException si une variable n'est pas instanciée
     */
    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (!assignment.containsKey(v1) || !assignment.containsKey(v2)) {
            throw new IllegalArgumentException("Variables non instanciées");
        }

        Object value1 = assignment.get(v1);
        Object value2 = assignment.get(v2);

        // Si v1 n'est pas dans s1, l'implication est vraie
        if (!s1.contains(value1)) {
            return true;
        }

        // Sinon, v2 doit être dans s2
        return s2.contains(value2);
    }
    @Override 
    public String toString() {
    return "(" + v1 + " ∈ " + s1 + ") → (" + v2 + " ∈ " + s2 + ")";
    }
}