package planning;

import java.util.HashMap;
import java.util.Map;
import modelling.Variable;

/**
 * Action basique caractérisée par une précondition, un effet et un coût.
 * Applicable si l'état contient toutes les variables de la précondition
 * avec les bonnes valeurs.
 */
public class BasicAction implements Action {

    private Map<Variable, Object> precondition;
    private Map<Variable, Object> effect;
    private int cost;

    /**
     * Construit une action basique.
     *
     * @param precondition les conditions d'applicabilité
     * @param effect       les modifications d'état
     * @param cost         le coût de l'action
     */
    public BasicAction(Map<Variable, Object> precondition,
                       Map<Variable, Object> effect,
                       int cost) {
        this.precondition = precondition;
        this.effect = effect;
        this.cost = cost;
    }

    @Override
    public boolean isApplicable(Map<Variable, Object> state) {
        for (Variable variable : precondition.keySet()) {
            if (!state.containsKey(variable)) {
                return false;
            }
            if (!precondition.get(variable).equals(state.get(variable))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retourne une copie de l'état avec les variables de l'effet modifiées.
     *
     * @param state l'état courant
     * @return le nouvel état
     */
    @Override
    public Map<Variable, Object> successor(Map<Variable, Object> state) {
        Map<Variable, Object> newState = new HashMap<>(state);
        for (Variable variable : effect.keySet()) {
            newState.put(variable, effect.get(variable));
        }
        return newState;
    }

    @Override
    public int getCost() {
        return cost;
    }
   
    // BasicAction
    @Override
    public String toString() {
        return "Action(pre=" + precondition + ", eff=" + effect + ", cost=" + cost + ")";
    }
}