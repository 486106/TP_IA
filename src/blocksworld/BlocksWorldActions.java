package blocksworld;

import java.util.*;
import planning.*;
import modelling.Variable;

/**
 * Exercice 6 : les 4 types d'actions du monde des blocs.
 * 
 * 1. Déplacer b de b' (bloc) vers b'' (bloc)
 * 2. Déplacer b de b' (bloc) vers pile vide p
 * 3. Déplacer b du dessous de pile p vers b'' (bloc)
 * 4. Déplacer b du dessous de pile p vers pile vide p'
 */
public class BlocksWorldActions {

    private BlocksWorldVariables bwVars;
    private Set<Action> actions;

    public BlocksWorldActions(BlocksWorldVariables bwVars) {
        this.bwVars = bwVars;
        this.actions = new HashSet<>();
        createActions();
    }

    private void createActions() {
        int n = bwVars.getNbBlocks();
        int m = bwVars.getNbPiles();

        // ============================================
        // Action 1 : déplacer b de b1 (bloc) vers b2 (bloc)
        // ============================================
        for (int b = 0; b < n; b++) {
            for (int b1 = 0; b1 < n; b1++) {
                for (int b2 = 0; b2 < n; b2++) {
                    if (b != b1 && b != b2 && b1 != b2) {
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(bwVars.getOn(b), b1);
                        pre.put(bwVars.getFixed(b), false);
                        pre.put(bwVars.getFixed(b2), false);

                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(bwVars.getOn(b), b2);
                        eff.put(bwVars.getFixed(b1), false);
                        eff.put(bwVars.getFixed(b2), true);

                        actions.add(new BasicAction(pre, eff, 1));
                    }
                }
            }
        }

        // ============================================
        // Action 2 : déplacer b de b1 (bloc) vers pile p
        // ============================================
        for (int b = 0; b < n; b++) {
            for (int b1 = 0; b1 < n; b1++) {
                for (int p = 1; p <= m; p++) {
                    if (b != b1) {
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(bwVars.getOn(b), b1);
                        pre.put(bwVars.getFixed(b), false);
                        pre.put(bwVars.getFree(p), true);

                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(bwVars.getOn(b), -p);
                        eff.put(bwVars.getFixed(b1), false);
                        eff.put(bwVars.getFree(p), false);

                        actions.add(new BasicAction(pre, eff, 1));
                    }
                }
            }
        }

        // ============================================
        // Action 3 : déplacer b du dessous de pile p vers b2 (bloc)
        // ============================================
        for (int b = 0; b < n; b++) {
            for (int p = 1; p <= m; p++) {
                for (int b2 = 0; b2 < n; b2++) {
                    if (b != b2) {
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(bwVars.getOn(b), -p);
                        pre.put(bwVars.getFixed(b), false);
                        pre.put(bwVars.getFixed(b2), false);

                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(bwVars.getOn(b), b2);
                        eff.put(bwVars.getFree(p), true);
                        eff.put(bwVars.getFixed(b2), true);

                        actions.add(new BasicAction(pre, eff, 1));
                    }
                }
            }
        }

        // ============================================
        // Action 4 : déplacer b du dessous de pile p vers pile p2
        // ============================================
        for (int b = 0; b < n; b++) {
            for (int p = 1; p <= m; p++) {
                for (int p2 = 1; p2 <= m; p2++) {
                    if (p != p2) {
                        Map<Variable, Object> pre = new HashMap<>();
                        pre.put(bwVars.getOn(b), -p);
                        pre.put(bwVars.getFixed(b), false);
                        pre.put(bwVars.getFree(p2), true);

                        Map<Variable, Object> eff = new HashMap<>();
                        eff.put(bwVars.getOn(b), -p2);
                        eff.put(bwVars.getFree(p), true);
                        eff.put(bwVars.getFree(p2), false);

                        actions.add(new BasicAction(pre, eff, 1));
                    }
                }
            }
        }
    }

    public Set<Action> getActions() { return actions; }
    public BlocksWorldVariables getBwVars() { return bwVars; }
}