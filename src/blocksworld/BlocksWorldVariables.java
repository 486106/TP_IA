package blocksworld;

import java.util.*;
import modelling.Variable;

/**
 * Exercice 1 : variables du monde des blocs.
 * - on_b  : sur quoi est posé le bloc b (bloc ou pile)
 * - fixed_b : le bloc b est-il indéplaçable ?
 * - free_p  : la pile p est-elle libre ?
 */
public class BlocksWorldVariables {

    private int nbBlocks;
    private int nbPiles;
    private Set<Variable> variables;
    private Map<Variable, Set<Object>> domains;

    public BlocksWorldVariables(int nbBlocks, int nbPiles) {
        this.nbBlocks = nbBlocks;
        this.nbPiles = nbPiles;
        this.variables = new HashSet<>();
        this.domains = new HashMap<>();
        createVariables();
    }

    private void createVariables() {
        // Variables on_b : domaine = {-p,...,-1, 0,...,n-1} \ {b}
        for (int b = 0; b < nbBlocks; b++) {
            Set<Object> domain = new HashSet<>();
            for (int p = 1; p <= nbPiles; p++) domain.add(-p);
            for (int b2 = 0; b2 < nbBlocks; b2++) if (b2 != b) domain.add(b2);
            Variable on = new Variable("on_" + b, domain);
            variables.add(on);
            domains.put(on, domain);
        }
        // Variables fixed_b : booléennes
        for (int b = 0; b < nbBlocks; b++) {
            Variable fixed = new Variable("fixed_" + b, Set.of(true, false));
            variables.add(fixed);
            domains.put(fixed, Set.of(true, false));
        }
        // Variables free_p : booléennes
        for (int p = 1; p <= nbPiles; p++) {
            Variable free = new Variable("free_" + p, Set.of(true, false));
            variables.add(free);
            domains.put(free, Set.of(true, false));
        }
    }

    public Set<Variable> getVariables() { return variables; }
    public Map<Variable, Set<Object>> getDomains() { return domains; }
    public int getNbBlocks() { return nbBlocks; }
    public int getNbPiles() { return nbPiles; }

    public Variable getOn(int b) { return find("on_" + b); }
    public Variable getFixed(int b) { return find("fixed_" + b); }
    public Variable getFree(int p) { return find("free_" + p); }

    private Variable find(String name) {
        for (Variable v : variables) if (v.getName().equals(name)) return v;
        return null;
    }

    @Override
    public String toString() {
        return "BlocksWorld{nbBlocks=" + nbBlocks
                + ", nbPiles=" + nbPiles
                + ", variables=" + variables.size()
                + ", domains=" + domains.size() + "}";
    }
}