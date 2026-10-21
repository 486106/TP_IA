package cp;

import java.util.Map;
import java.util.Set;
import modelling.Variable;

/**
 * Heuristique qui choisit la variable en fonction de la taille de son domaine.
 */
public class DomainSizeVariableHeuristic implements VariableHeuristic {

    private boolean preferLargest; // true = plus grand domaine, false = plus petit

    /**
     * Construit l'heuristique.
     *
     * @param preferLargest true pour préférer le plus grand domaine, false pour le plus petit
     */
    public DomainSizeVariableHeuristic(boolean preferLargest) {
        this.preferLargest = preferLargest;
    }

    @Override
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains) {
        Variable bestVar = null;
        int bestSize = preferLargest ? -1 : Integer.MAX_VALUE;

        for (Variable v : variables) {
            int size = domains.get(v).size();

            if (preferLargest) {
                if (size > bestSize) {
                    bestSize = size;
                    bestVar = v;
                }
            } else {
                if (size < bestSize) {
                    bestSize = size;
                    bestVar = v;
                }
            }
        }

        return bestVar;
    }
}