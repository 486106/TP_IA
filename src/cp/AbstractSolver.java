package cp;

import java.util.Map;
import java.util.Set;
import modelling.Variable;
import modelling.Constraint;


public abstract class AbstractSolver implements Solver {

    protected Set<Variable> variables;
    protected Set<Constraint> constraints;

    public AbstractSolver(Set<Variable> variables, Set<Constraint> constraints) {
        this.variables = variables;
        this.constraints = constraints;
    }


    public boolean isConsistent(Map<Variable, Object> assignment) {
    for (Constraint c : constraints) {
        // Vérifier si la portée est entièrement instanciée
        boolean scopeInstantiated = true;
        for (Variable v : c.getScope()) {
            if (!assignment.containsKey(v)) {
                scopeInstantiated = false;
                break;
            }
        }
        
        // Si la portée est instanciée, tester la contrainte
        if (scopeInstantiated) {
            if (!c.isSatisfiedBy(assignment)) {
                return false;
            }
        }
    }
    return true;
}
}