package blocksworld;

import java.util.*;
import modelling.*;


/**
 * Exercice 11 : propositionnalisation des états du monde des blocs.
 * Transforme un état (Map<Variable,Object>) en un ensemble de BooleanVariable.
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
        // on_{b, b'} : b est sur b'
        for (int b = 0; b < nbBlocks; b++) {
            for (int b2 = 0; b2 < nbBlocks; b2++) {
                if (b != b2) {
                    variables.add(new BooleanVariable("on_" + b + "_" + b2));
                }
            }
        }
        // on-table_{b, p} : b est sur la table dans la pile p
        for (int b = 0; b < nbBlocks; b++) {
            for (int p = 1; p <= nbPiles; p++) {
                variables.add(new BooleanVariable("on-table_" + b + "_" + p));
            }
        }
        // fixed_b
        for (int b = 0; b < nbBlocks; b++) {
            variables.add(new BooleanVariable("fixed_" + b));
        }
        // free_p
        for (int p = 1; p <= nbPiles; p++) {
            variables.add(new BooleanVariable("free_" + p));
        }
    }

    /**
     * Convertit un état (Map<Variable,Object>) en un ensemble de BooleanVariable.
     */
    public Set<BooleanVariable> toInstance(Map<Variable, Object> state, BlocksWorldVariables bwVars) {
        Set<BooleanVariable> instance = new HashSet<>();
        for (int b = 0; b < nbBlocks; b++) {
            Object onValue = state.get(bwVars.getOn(b));
            if (onValue instanceof Integer) {
                int v = (Integer) onValue;
                if (v >= 0) {
                    // b est sur le bloc v
                    instance.add(findVar("on_" + b + "_" + v));
                } else {
                    // b est sur la table dans la pile -v
                    instance.add(findVar("on-table_" + b + "_" + (-v)));
                }
            }
        }
        // fixed_b
        for (int b = 0; b < nbBlocks; b++) {
            if (Boolean.TRUE.equals(state.get(bwVars.getFixed(b)))) {
                instance.add(findVar("fixed_" + b));
            }
        }
        // free_p
        for (int p = 1; p <= nbPiles; p++) {
            if (Boolean.TRUE.equals(state.get(bwVars.getFree(p)))) {
                instance.add(findVar("free_" + p));
            }
        }
        return instance;
    }

    private BooleanVariable findVar(String name) {
        for (BooleanVariable v : variables) {
            if (v.getName().equals(name)) return v;
        }
        return null;
    }

    public Set<BooleanVariable> getVariables() { return variables; }
}
