package cp;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant un solveur de contraintes.
 * Un solveur cherche une affectation qui satisfait toutes les contraintes.
 */
public interface Solver {

    /**
     * Résout le problème de satisfaction de contraintes.
     * @return une solution (Map<Variable, Object>) ou null s'il n'y en a pas.
     */
    Map<Variable, Object> solve();
}