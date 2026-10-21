package cp;

import java.util.Map;
import java.util.Set;
import modelling.Variable;
import modelling.Constraint;

/**
 * Heuristique qui choisit la variable en fonction du nombre de contraintes
 * dans lesquelles elle apparaît.
 */
public class NbConstraintsVariableHeuristic implements VariableHeuristic {

    private Set<Constraint> constraints;
    private boolean preferMost; // true = plus de contraintes, false = moins

    /**
     * Construit l'heuristique.
     *
     * @param constraints l'ensemble des contraintes
     * @param preferMost  true pour préférer le plus de contraintes, false pour le moins
     */
    public NbConstraintsVariableHeuristic(Set<Constraint> constraints, boolean preferMost) {
        this.constraints = constraints;
        this.preferMost = preferMost;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVar = null;
        int bestCount = preferMost ? -1 : Integer.MAX_VALUE;

        for (Variable v : variables) {
            int count = 0;
            for (Constraint c : constraints) {
                if (c.getScope().contains(v)) {
                    count++;
                }
            }

            if (preferMost) {
                if (count > bestCount) {
                    bestCount = count;
                    bestVar = v;
                }
            } else {
                if (count < bestCount) {
                    bestCount = count;
                    bestVar = v;
                }
            }
        }

        return bestVar;
    }
}