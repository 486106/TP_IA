package blocksworld;

import java.util.*;
import planning.Heuristic;
import modelling.Variable;

/**
 * Exercice 7 : heuristiques admissibles pour le monde des blocs.
 * 
 * h1 : nombre de blocs mal placés (on_b ≠ goal_on_b).
 *      → admissible : chaque action déplace un bloc, donc au moins 1 action par bloc mal placé.
 * 
 * h2 : nombre de blocs mal placés ET dont la cible est un bloc (pas une table).
 *      → admissible : h2 ≤ h1, et h1 est admissible.
 *      → plus informée que h1 (elle se rapproche du vrai coût).
 */
public class BlocksWorldHeuristics {

    /** Heuristique 1 : nombre de blocs mal placés. */
    public static Heuristic h1(Map<Variable, Object> goal) {
        return state -> {
            int count = 0;
            for (Variable v : goal.keySet()) {
                if (v.getName().startsWith("on_")) {
                    if (!goal.get(v).equals(state.get(v))) count++;
                }
            }
            return count;
        };
    }

    /** Heuristique 2 : blocs mal placés dont la cible est un bloc. */
    public static Heuristic h2(Map<Variable, Object> goal) {
        return state -> {
            int count = 0;
            for (Variable v : goal.keySet()) {
                if (v.getName().startsWith("on_")) {
                    Object g = goal.get(v);
                    Object s = state.get(v);
                    if (g instanceof Integer && (Integer) g >= 0) {
                        if (!g.equals(s)) count++;
                    }
                }
            }
            return count;
        };
    }
}