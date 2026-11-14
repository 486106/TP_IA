package blocksworld;

import java.util.*;
import modelling.BooleanVariable;
import modelling.Variable;

/**
 * Exercice 11 : propositionnalisation des états du monde des blocs.
 * 
 * Variables booléennes :
 * - on_{b,b'}    : vrai si b est directement sur b'
 * - on-table_{b,p} : vrai si b est sur la table dans la pile p
 * - fixed_b      : vrai si b est indéplaçable
 * - free_p       : vrai si la pile p est libre
 */
public class BlocksWorldPropositional {

    private int nbBlocks;
    private int nbPiles;
    private Set<BooleanVariable> variables;

    public BlocksWorldPropositional(int nbBlocks, int nbPiles) {
        this.nbBlocks = nbBlocks;
        this.nbPiles = nbPiles;
        this.variables = new HashSet<>();
        createVariables();
    }

    private void createVariables() {
        // on_{b,b'}
        for (int b = 0; b < nbBlocks; b++)
            for (int b2 = 0; b2 < nbBlocks; b2++)
                if (b != b2)
                    variables.add(new BooleanVariable("on_" + b + "_" + b2));

        // on-table_{b,p}
        for (int b = 0; b < nbBlocks; b++)
            for (int p = 1; p <= nbPiles; p++)
                variables.add(new BooleanVariable("on-table_" + b + "_" + p));

        // fixed_b
        for (int b = 0; b < nbBlocks; b++)
            variables.add(new BooleanVariable("fixed_" + b));

        // free_p
        for (int p = 1; p <= nbPiles; p++)
            variables.add(new BooleanVariable("free_" + p));
    }

    /**
     * Convertit un état (List<List<Integer>>) en instance (Set<BooleanVariable>).
     * Chaque pile est une liste de blocs (indice 0 = bas de la pile).
     */
    public Set<BooleanVariable> toInstance(List<List<Integer>> state) {
        Set<BooleanVariable> instance = new HashSet<>();
        boolean[] hasBlockAbove = new boolean[nbBlocks];
        boolean[] pileUsed = new boolean[nbPiles + 1];

        for (int p = 1; p <= nbPiles; p++) {
            List<Integer> stack = state.get(p - 1);
            if (stack.isEmpty()) continue;
            pileUsed[p] = true;

            // Bloc du bas sur la table dans la pile p
            int bottom = stack.get(0);
            instance.add(find("on-table_" + bottom + "_" + p));

            // Pour chaque bloc au-dessus d'un autre
            for (int i = 1; i < stack.size(); i++) {
                int b = stack.get(i);
                int under = stack.get(i - 1);
                instance.add(find("on_" + b + "_" + under));
                hasBlockAbove[under] = true;
            }
        }

        // fixed_b
        for (int b = 0; b < nbBlocks; b++)
            if (hasBlockAbove[b]) instance.add(find("fixed_" + b));

        // free_p
        for (int p = 1; p <= nbPiles; p++)
            if (!pileUsed[p]) instance.add(find("free_" + p));

        return instance;
    }

    /**
     * Convertit un état (Map<Variable,Object>) en instance.
     */
    public Set<BooleanVariable> toInstance(Map<Variable, Object> state, BlocksWorldVariables bwVars) {
        Set<BooleanVariable> instance = new HashSet<>();
        for (int b = 0; b < nbBlocks; b++) {
            Object on = state.get(bwVars.getOn(b));
            if (on instanceof Integer) {
                int v = (Integer) on;
                if (v >= 0) instance.add(find("on_" + b + "_" + v));
                else instance.add(find("on-table_" + b + "_" + (-v)));
            }
            if (Boolean.TRUE.equals(state.get(bwVars.getFixed(b))))
                instance.add(find("fixed_" + b));
        }
        for (int p = 1; p <= nbPiles; p++)
            if (Boolean.TRUE.equals(state.get(bwVars.getFree(p))))
                instance.add(find("free_" + p));
        return instance;
    }

    private BooleanVariable find(String name) {
        for (BooleanVariable v : variables) if (v.getName().equals(name)) return v;
        return null;
    }

    public Set<BooleanVariable> getVariables() { return variables; }
}