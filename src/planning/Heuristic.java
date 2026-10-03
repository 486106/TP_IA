package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant une heuristique.
 * Estime le coût restant pour atteindre le but depuis un état.
 */
public interface Heuristic {

    /**
     * Estime le coût restant depuis un état jusqu'au but.
     *
     * @param state l'état courant
     * @return une estimation du coût restant
     */
    float estimate(Map<Variable, Object> state);
}