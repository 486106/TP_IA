package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant un but à atteindre.
 */
public interface Goal {

    /**
     * Vérifie si un état satisfait le but.
     *
     * @param state l'état à tester
     * @return true si le but est satisfait
     */
    boolean isSatisfiedBy(Map<Variable, Object> state);
}