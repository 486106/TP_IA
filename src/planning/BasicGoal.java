package planning;

import java.util.Map;
import modelling.Variable;

public class BasicGoal implements Goal {
    private Map<Variable, Object> partialInstantiation;
    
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
}