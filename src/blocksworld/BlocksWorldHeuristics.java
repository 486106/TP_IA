package blocksworld;

import java.util.*;
import planning.Heuristic;
import modelling.Variable;

/**
 * Exercice 7 : heuristiques admissibles pour le monde des blocs.
 */
public class BlocksWorldHeuristics {

    /**
     * Heuristique 1 : nombre de blocs mal placés.
     */
    public static Heuristic h1(Map<Variable, Object> goal) {
        return new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                int count = 0;
                for (Variable v : goal.keySet()) {
                    if (v.getName().startsWith("on_")) {
                        if (!goal.get(v).equals(state.get(v))) count++;
                    }
                }
                return count;
            }
        };
    }

    /**
     * Heuristique 2 : nombre de blocs qui ne sont pas sur le bon bloc.
     */
    public static Heuristic h2(Map<Variable, Object> goal) {
        return new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                int count = 0;
                for (Variable v : goal.keySet()) {
                    if (v.getName().startsWith("on_")) {
                        Object g = goal.get(v);
                        Object s = state.get(v);
                        if (g instanceof Integer && (Integer)g >= 0) {
                            if (!g.equals(s)) count++;
                        }
                    }
                }
                return count;
            }
        };
    }
}
