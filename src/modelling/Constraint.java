package modelling;

import java.util.Map;
import java.util.Set;

/**
 * Interface représentant une contrainte sur un ensemble de variables.
 */
public interface Constraint {

    /**
     * @return l'ensemble des variables concernées par la contrainte
     */
    Set<Variable> getScope();

    /**
     * Vérifie si la contrainte est satisfaite par une affectation.
     *
     * @param instantiation l'affectation des variables
     * @return true si la contrainte est satisfaite
     */
    boolean isSatisfiedBy(Map<Variable, Object> instantiation);
}