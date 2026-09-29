package planning;

import java.util.HashMap;
import java.util.Map;

import modelling.Variable; 
public class BasicAction implements Action {

    private Map<Variable, Object> precondition;
    private Map<Variable, Object> effect;
    private int cost;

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
}