package planning;

import java.util.Map;
import modelling.Variable;

/**
 * But basique décrit par une instanciation partielle de variables.
 * Satisfait si l'état contient toutes les variables du but avec les bonnes valeurs.
 */
public class BasicGoal implements Goal {

    private Map<Variable, Object> partialInstantiation;

    /**
     * Construit un but à partir d'une instanciation partielle.
     *
     * @param partialInstantiation les variables et valeurs à satisfaire
     */
    public BasicGoal(Map<Variable, Object> partialInstantiation) {
        this.partialInstantiation = partialInstantiation;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> state) {
        for (Variable variable : partialInstantiation.keySet()) {
            if (!state.containsKey(variable)) {
                return false;
            }
            if (!partialInstantiation.get(variable).equals(state.get(variable))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "Goal" + partialInstantiation;
    }
}